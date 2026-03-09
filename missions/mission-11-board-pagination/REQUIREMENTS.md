# REQUIREMENTS

## 기능 요구사항

### 게시글 목록 조회

* `GET /posts?page={page}&size={size}&sort={sort}`
* `page` 기본값 0, 최소 0
* `size` 기본값 10, 허용 범위 1~50
* `sort` 기본값 `createdAt,desc`
* `sort` 허용값: `createdAt,desc`, `createdAt,asc`
* 허용되지 않은 파라미터는 400

### 응답 규칙

응답 JSON에는 다음 필드를 포함해야 한다.

* `content`: 게시글 목록
* `page`: 현재 페이지 번호
* `size`: 페이지 크기
* `totalElements`: 전체 게시글 수
* `totalPages`: 전체 페이지 수
* `hasNext`: 다음 페이지 존재 여부

### 정렬 규칙

* `createdAt,desc` -> 최신순
* `createdAt,asc` -> 오래된순
* 정렬이 실제 결과 순서에 반영되어야 한다.

## 예외 처리 규칙

* `page < 0` -> 400
* `size < 1` 또는 `size > 50` -> 400
* 허용되지 않은 `sort` -> 400

## 제약 사항

* DB 페이징 쿼리를 사용해야 한다.
* 전체 조회 후 애플리케이션 메모리에서 잘라내는 방식은 금지한다.
