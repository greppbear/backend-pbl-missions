# TEST_SPEC

## 공개 테스트 범위

1. CRUD 기능
* 작성/단건조회/목록조회/수정/삭제

2. 입력 검증
* title/content null/blank -> 400

3. 예외 처리
* 없는 id 조회/수정/삭제 -> 404
* 삭제 성공 시 204

4. 응답 규칙
* 목록 최신순 정렬
* 수정 시 `updatedAt` 변경

## Edge Case 범위

* 빈 목록 조회
* title/content 경계 길이

## Hidden Test 카테고리

* Entity 직접 노출
* createdAt/updatedAt 처리 오류
* 상태 코드 불일치
* 목록 정렬 미적용
