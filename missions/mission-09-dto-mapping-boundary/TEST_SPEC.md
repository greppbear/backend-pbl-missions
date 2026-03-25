# Test Spec

## public test에서 보는 것

- 목록 응답이 요약 DTO인지
- 상세 응답이 상세 DTO인지
- 내부 필드가 노출되지 않는지
- 존재하지 않는 게시글 조회 시 404를 반환하는지

## hidden test에서 추가로 볼 것

- Controller가 엔티티를 직접 반환하지 않는지
- 목록/상세 DTO를 같은 타입으로 뭉개지 않았는지
- DTO를 하드코딩 JSON으로 우회하지 않았는지
