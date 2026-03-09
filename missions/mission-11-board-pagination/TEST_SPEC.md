# TEST_SPEC

## 공개 테스트 범위

1. 기본 조회
* 기본값(`page=0,size=10,sort=createdAt,desc`) 적용
* 응답 구조(content + 메타데이터) 검증

2. 파라미터 적용
* page 이동 시 결과 변경
* size 변경 시 페이지 크기 반영
* asc/desc 정렬 반영

3. 입력 검증
* 음수 page -> 400
* 범위 밖 size -> 400
* 허용되지 않은 sort -> 400

## Edge Case 범위

* 데이터가 0건일 때 `content=[]`, `totalElements=0`
* 마지막 페이지에서 `hasNext=false`
* totalElements가 size의 배수가 아닌 경우 totalPages 계산

## Hidden Test 카테고리

* 메모리 페이징 구현
* 정렬 파라미터 무시
* 메타데이터 계산 오류
* 경계값 검증 누락
