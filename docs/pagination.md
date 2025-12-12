# 📄 Pagination / Sorting 규약 (GET Query)

목록 조회 API는 아래의 공통 페이징/정렬 규약을 따릅니다.

## ✅ 공통 Query Params (모든 목록 API)

| 파라미터   |     타입 |  기본값 | 설명                  |
|--------|-------:|-----:|---------------------|
| `page` | number |  `1` | **1부터 시작**하는 페이지 번호 |
| `size` | number | `10` | 페이지 크기              |

### 규칙

- 요청은 **1-base**(`page=1`)로 받습니다.
- 내부적으로는 Spring Data `Pageable`이 **0-base**이므로 `page - 1`로 변환합니다.
    - 예: `page=1` → `PageRequest.of(0, size)`
- `page`, `size`는 누락 가능하며, 누락 시 기본값이 적용됩니다.
- `page`/`size`가 1 미만이면 `400 Bad Request`로 처리됩니다. (Validation)

### 예시

- `GET /v1/notices?page=1&size=10`
- `GET /v1/members?page=2&size=20`

> ⚠️ 주의: `page.page=...` 같은 중첩 쿼리는 사용하지 않습니다. (평탄 쿼리만 허용)

---

## ✅ 관리자 목록 Query Params (정렬 선택 가능)

관리자 목록 API는 공통 페이징 파라미터 외에 정렬 파라미터를 추가로 받습니다.

| 파라미터        | 타입   | 기본값       | 설명                    |
|-------------|------|-----------|-----------------------|
| `sort`      | enum | (도메인별 상이) | 정렬 필드 (화이트리스트 enum)   |
| `direction` | enum | `DESC`    | 정렬 방향 (`ASC`, `DESC`) |

### 규칙

- `sort`는 **도메인별 SortType enum** 값만 허용합니다. (화이트리스트)
    - 예: 공지사항 관리자 목록은 `NoticeSortType`
- `direction`은 `ASC` / `DESC`만 허용합니다.
- `sort`/`direction`이 누락되면 **각 관리자 요청 DTO에서 기본값을 확정**합니다. (meaning-fixed DTO)

### 예시 (공지사항 관리자 목록)

- `GET /v1/admin/notices?page=1&size=20&sort=CREATED_AT&direction=DESC`
- `GET /v1/admin/notices?page=1&size=20&sort=VIEW_COUNT&direction=ASC`

---

## ✅ 정렬 정책 (일반 사용자 목록)

일반 사용자 목록 API는 **정렬을 요청으로 받지 않고**, 각 API의 정책에 따라 고정 정렬을 적용합니다.

### 예시 (공지사항 일반 목록)

- pinned 우선 → 최신순
    - `PINNED DESC` → `CREATED_AT DESC`

---

## 🧱 구현 구조 요약

### 입력값 DTO (Input/Transport)

- `PageRequestDto`는 `page/size` 입력을 담고, 내부에서 `pageOrDefault()/sizeOrDefault()`로 기본값을 적용합니다.
- 공통 DTO이므로 도메인 정렬 정책을 포함하지 않습니다.

### 의미 확정 DTO (Normalized/Policy)

- 관리자 정렬 요청(`NoticesAdminRequest` 등)은 `sort/direction` 기본값을 생성 시점에 확정하고, `toSort()` 또는 `toPageableSort()`로 `Sort`를
  생성합니다.

