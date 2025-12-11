# 📘 DTO / Response Naming Rules

본 문서는 API 응답 객체(DTO)의 네이밍 규칙을 통일하여 유지보수성과 가독성을 높이기 위해 정의한 규칙입니다.

---

## 1. 기본 원칙

### ✔ 단일 리소스(엔티티)의 상세 조회 응답

- 형식: `XxxResponse`
- 도메인 객체의 “전체 상세 정보”를 표현함
- 예:
    - `NoticeResponse`
    - `MemberResponse`
    - `NoticeCommentResponse`

---

### ✔ 목록 조회 결과(리스트 전체를 감싸는 래퍼)

- 형식: `XxxesResponse` 또는 `XxxListResponse`
- 복수형 형태를 사용하거나, 명시적으로 List 를 표시함
- 내부에는 `items`(권장) 필드가 존재

예:

```java
public class NoticesResponse {
    List<NoticeSummaryResponse> items;
}
```

다른 예:

- MembersResponse
- NoticeCommentsResponse

---

### ✔ 목록 아이템(요약 정보) DTO

- 형식: XxxSummaryResponse (권장)
- 리스트 내부에서 사용하는 요약용 DTO
- 상세 정보보다 필드가 적고, 목록에 필요한 최소 필드만 포함
- 가장 널리 사용되고 직관적인 네이밍 패턴

예:

- MemberSummaryResponse
- NoticeSummaryResponse
- NoticeCommentSummaryResponse

### Summary를 사용하는 이유

→ “요약된 정보”라는 의미를 명확하게 전달하고, 팀/코드베이스 간 일관성 유지가 좋음.

---

## 2. 네이밍 구조 요약

| 목적                | 네이밍                              | 예시                           |
|-------------------|----------------------------------|------------------------------|
| 단건 상세 조회          | XxxResponse                      | NoticeResponse               |
| 목록 래퍼(다건 응답)      | XxxesResponse or XxxListResponse | NoticeCommentsResponse       |
| 목록 내부 아이템(요약 DTO) | XxxSummaryResponse               | NoticeCommentSummaryResponse |

---

## 3. 네이밍 예시 — Notice 도메인 기준

### ✔ Notice 단건 조회

```java
public class NoticeResponse {
// ...
}
```

### ✔ Notice 목록 조회

```java
public class NoticesResponse {
    private List<NoticeSummaryResponse> items;
}
```

### ✔ Notice 목록 아이템

```java
public record NoticeSummaryResponse(
        Long noticeId,
        String title,
        String createdAt
) {}
```

---

## 4. MapStruct 매핑 규칙

### ✔ SummaryResponse 매핑 방법 예시

```java

@Mapper(componentModel = "spring")
public interface NoticeMapper {

    @Mapping(source = "id", target = "noticeId")
    NoticeSummaryResponse toSummary(Notice notice);

    List<NoticeSummaryResponse> toSummary(List<Notice> notices);

    NoticeResponse toResponse(Notice notice);

}
```

--- 

## 5. 필드 네이밍 컨벤션

### ✔ 목록 래퍼의 필드명

- 기본: items
- 페이징이 있다면:
- items
- totalCount
- page, size 등 페이징 필드 추가 가능

### ✔ ID 필드

- xxxId 형태 유지
- 예: noticeId, noticeCommentId, memberId

---

## 6. 지양하는 네이밍

### 아래 형태는 불필요하게 복잡하거나 일관성이 떨어지므로 지양함.

- XxxItemResponse
- XxxListItemResponse
- XxxDto (용도가 모호함)
- XxxListDto
- XxxShortResponse (Summary 보다 불명확)
- XxxPreviewResponse (도메인에 따라 의미 달라짐)

---

## 7. Naming Rule TL;DR

- 단건: XxxResponse
- 리스트 래퍼: XxxesResponse
- 리스트 아이템: XxxSummaryResponse

이 세 가지 형태로만 통일하면
전체 API 문서, 네이밍, 코드 흐름이 매우 깔끔하게 정리됨.
