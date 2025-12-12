# 📌 Project Summary (3-Line Overview)

- Spring Boot 기반 경량 클린 아키텍처 백엔드 프로젝트
- 멤버 인증/관리 API 중심 구조
- Domain Model + ValueObject + UseCase 기반 설계

---

# 📝 Project Overview

- **Java 17**
- **Amazon Corretto JDK 21.0.7**
- **Spring Boot 4.0.0**

이 프로젝트는 도메인 중심으로 구성된 경량 클린 아키텍처 패턴을 사용하며,  
`api → application → domain → infra` 흐름을 통해 명확하게 역할을 분리한다.

---

# 🔧 프로젝트 설정

## ✔ Profiles

`application.yml`에서 활성 프로필 설정:

- **local**: 기본 데이터 포함
- **prod**: 환경 변수 기반의 민감 정보 설정

---

# 🕓 Audit 설정

- 로그인 시 발급되는 `Authentication` 정보에서 사용자 식별값을 가져와 자동으로 Audit 필드 저장
- `BaseAuditEntity`를 추상 클래스로 두고 공통 Audit 필드 제공

---

# 📦 공통 API 응답 규격

## ✔ 성공 응답 – `ResultResponse`

| 필드      | 설명      |
|---------|---------|
| code    | 비즈니스 코드 |
| message | 메시지     |
| data    | 응답 데이터  |

## ✔ 실패 응답 – `ErrorResponse`

| 필드          | 설명       |
|-------------|----------|
| code        | 에러 코드    |
| message     | 메시지      |
| errorFields | 필드 오류 정보 |

> Swagger에는 `@CommonErrorResponses` 어노테이션으로 공통 오류를 자동 등록한다.

---

# 🔐 Validation

- 모든 Validation 메시지는 `messages.properties`에서 통합 관리

---

# 📁 디렉토리 구조 (member 기준)

```text
src/main/java/com/vardoong/journal/
├─ global/    # 전역 설정, 공통 에러/응답/예외
├─ domain/
│  ├─ member/
│  │  ├─ api/    # Controller, API DTO(Request/Response)
│  │  │  ├─ controller/
│  │  │  │  ├─ admin/
│  │  │  │  │  └─ MemberAdminController
│  │  │  │  └─ MemberController
│  │  │  ├─ dto/
│  │  │  │  ├─ request/
│  │  │  │  │  └─ MemberUpdateRequest
│  │  │  │  └─ response/
│  │  │  │     ├─ MemberDetailResponse
│  │  │  │     ├─ MemberListItemResponse
│  │  │  │     └─ MembersResponse
│  │  ├─ application/    # UseCase(Service), 내부 DTO
│  │  │  └─ service/
│  │  │     ├─ MemberCommandService
│  │  │     └─ MemberQueryService
│  │  ├─ domain/    # Entity, Repository Interface, Domain 모델
│  │  │  ├─ model/
│  │  │  │  ├─ Member
│  │  │  │  ├─ Role
│  │  │  │  ├─ MemberRole
│  │  │  │  ├─ MemberRoleId
│  │  │  │  └─ MemberRepository
│  │  │  └─ vo/
│  │  │  │  ├─ Address
│  │  │  │  ├─ Email
│  │  │  │  └─ MobileNo
│  │  └─ infra/    # 외부 연동, JPA 구현체, Mapper 등
│  │     ├─ JpaMemberRepository
│  │     └─ MemberMapper
│ ...
```

---

# 📌 디렉토리 역할 요약

### **api**

- 외부와 맞닿는 Web 계층
- Controller + Request/Response DTO
- 비즈니스 로직 없음

### **application**

- 도메인 로직을 조합해 UseCase 처리
- Command / Query 분리(선택)
- 트랜잭션 처리 담당

### **domain**

- 핵심 비즈니스 규칙
- Entity, ValueObject, Repository 인터페이스

### **infra**

- 실제 기술 구현체(JPA, 외부 API, Mapper)
- Domain의 Repository 인터페이스 구현

---

## 🧭 Domain Data Flow (VO 중심 흐름도)

```mermaid
sequenceDiagram
    autonumber
    participant R as Request DTO
    participant S as AuthService
    participant V as Value Objects
    participant E as Member Entity

    R->>S: SignupRequest(email, mobileNo, address...)
    S->>V: new Email(), new MobileNo(), new Address()
    V-->>S: 검증 성공된 VO 반환
    S->>E: Member 엔티티 생성
    E-->>S: Valid Entity 생성
```

---

# 🔄 서비스 흐름도

아래는 Member 도메인의 기본 요청 처리 흐름을 보여주는 서비스 흐름도입니다.

```mermaid
sequenceDiagram
    autonumber
    participant C as Controller
    participant S as Application Service
    participant R as Domain Repository
    participant D as DB

    C->>S: 요청 처리 (Command/Query)
    S->>R: 도메인 조회/저장 요청
    R->>D: JPA/Hibernate DB 접근
    D-->>R: 조회/저장 결과 반환
    R-->>S: Domain Entity 반환
    S-->>C: Response DTO 변환 후 반환
```

- 이 흐름도는 `Controller → Service → Repository → DB` 중심의 경량 클린 아키텍처 구조를 반영합니다.

---

# 📘 Swagger 문서

- Swagger UI: `/swagger-ui/index.html`
- OpenAPI Docs: `/v3/api-docs`

요청/응답 스키마는 Controller DTO 기준으로 자동 생성됩니다.

--- 

# 🔒 Security

- Spring Security + JWT 인증 구조
- 허용 정책:
    - `/swagger-ui/**`, `/v3/api-docs/**`, `/v1/health`, `/v1/ping` → 허용
    - `/*/auth/**` → 로그인 / 회원가입 허용
    - `/admin/**` → ADMIN 권한 필요
    - 나머지 요청은 인증 필요

---

## 📘 DTO / Response 네이밍 규칙 (요약)

- **단건 상세 조회 응답**
    - 형식: `XxxDetailResponse`
    - 예) `MemberDetailResponse`, `NoticeDetailResponse`, `NoticeCommentDetailResponse`

- **목록 응답 래퍼 (리스트를 감싸는 객체)**
    - 형식: `XxxesResponse` 또는 `XxxListResponse`
    - 내부 필드명은 `items` 사용 권장
    - 예) `MembersResponse`, `NoticesResponse`, `NoticeCommentsResponse`

- **목록 아이템 DTO (요약 정보)**
    - 형식: `XxxSummaryResponse`
    - 목록에 보여줄 최소 정보만 포함하는 요약용 DTO
    - 예) `MemberSummaryResponse`, `NoticeSummaryResponse`, `NoticeCommentSummaryResponse`

- **ID 필드 네이밍**
    - 형식: `xxxId`
    - 예) `memberId`, `noticeId`, `noticeCommentId`

- 자세한 내용: [docs/naming-rule.md](docs/naming-rule)

---

# ⛔️ Error Handling / 예외 처리 규칙

- 공통 응답 포맷: `ResponseCode` + `ErrorResponse`
- 비즈니스 예외: `CommonException(ResponseCode)` 사용 (주로 서비스/컨트롤러 레이어)
- 도메인 예외: `DomainException` 하위 (`DomainNotFoundException`, `DomainDuplicateException` 등)
    - 도메인 계층에서는 `ResponseCode` 직접 사용 금지
    - `GlobalExceptionHandler`에서 도메인 예외 → ResponseCode로 매핑
- 로그 레벨
    - 예상 가능한 비즈니스/도메인 에러: WARN
    - 상태 이상/알 수 없는 에러: ERROR + stack trace
- 자세한 내용: [docs/error-handling.md](docs/error-handling.md)

---

# 📄 Pagination / Sorting 규약

목록 조회 API의 페이징/정렬(Query Params) 규칙은 아래 문서를 따릅니다.

- 공통: `page`, `size` (요청은 **1-base**, 내부 변환은 0-base)
- 관리자: `sort`, `direction` (도메인별 **화이트리스트 enum**만 허용)

👉 자세한 내용: [docs/pagination.md](docs/pagination.md)

---