# Requirements

## 기능 요구사항

1. `GET /posts`는 목록 전용 DTO를 반환한다.
2. `GET /posts/{id}`는 상세 전용 DTO를 반환한다.
3. 목록 응답에는 `id`, `title`, `authorName`, `createdAt`만 포함한다.
4. 상세 응답에는 `id`, `title`, `content`, `authorName`, `createdAt`를 포함한다.
5. `authorEmail`, `internalNote` 같은 내부 필드는 어떤 응답에도 노출하지 않는다.
6. 존재하지 않는 게시글 상세 조회 시 `404 Not Found`를 반환한다.

## 설계 규칙

1. Controller는 엔티티를 직접 응답으로 반환하지 않는다.
2. 목록 응답과 상세 응답은 목적이 다른 DTO여야 한다.
3. 하드코딩된 JSON 문자열로 테스트를 우회하지 않는다.
