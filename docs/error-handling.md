# 예외 및 응답 코드 설계

## 1. 책임 분리

- `ResponseCode`
    - 공통 에러 코드/메시지/HTTP status 사전
    - 가능한 한 coarse-grained 하게 유지 (`VALIDATION_FAILED`, `DUPLICATE`, `CONFLICT` 등)

- `CommonException`
    - 주로 서비스/컨트롤러 레이어에서 사용하는 비즈니스 예외
    - `ResponseCode`를 직접 들고 있으며, GlobalExceptionHandler에서 그대로 응답으로 변환

- 도메인 예외 (`DomainException` 계열)
    - `DomainException` (base)
    - `DomainNotFoundException`, `DomainDuplicateException`, `DomainValidationException`, `DomainStateException`,
      `DomainAccessDeniedException`
    - 도메인 계층에서는 `ResponseCode`를 알지 못한다.
    - GlobalExceptionHandler에서 ResponseCode로 매핑한다.

## 2. 사용 규칙

- 엔티티/VO 내부
    - 도메인 규칙 위반 → `Domain*Exception` 또는 `IllegalArgumentException`
    - `CommonException`, `ResponseCode` 사용 금지

- 서비스/애플리케이션 계층
    - 도메인 예외를 그대로 던지거나,
    - 상황에 따라 `CommonException(ResponseCode.XXX)` 직접 사용 가능

- 컨트롤러 계층
    - 직접 예외를 생성하기보단 서비스에서 넘어온 예외를 처리

## 3. 로그 정책

- `CommonException`
    - `[BUSINESS-EX]` prefix, 보통 ERROR + stack trace

- `DomainNotFoundException`, `DomainDuplicateException`, `DomainValidationException`
    - WARN, 요청 path/method/code/message 중심으로 출력

- `DomainStateException`, 알 수 없는 `Exception`
    - ERROR + stack trace

## 4. 스웨거 / 클라이언트 계약

- 클라이언트는 `ResponseCode`를 기준으로 에러를 판단한다.
- `ResponseCode`는 공통 코드 위주로 유지하고,
  세부 메시지는 도메인 예외의 message를 사용한다.