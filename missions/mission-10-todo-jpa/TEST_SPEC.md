# TEST_SPEC

## 공개 테스트 범위

1. API 회귀
* Mission 07의 생성/조회/목록/완료 동작 유지
* 기존 검증/예외(400/404/409) 유지

2. 영속성 검증
* 생성 후 다른 요청 컨텍스트에서 재조회 가능
* 완료 처리 후 상태가 DB에 반영
* createdAt 저장 여부 검증

3. 구조 검증
* JPA Entity + JpaRepository 사용 여부
* DTO/Entity 분리 여부

## Edge Case 범위

* title 길이 경계값(1, 100, 101)
* 없는 id 완료 처리
* 빈 목록 조회

## Hidden Test 카테고리

* 메모리 저장소 잔존
* 영속성 반영 누락(완료 상태 미저장)
* createdAt 누락 또는 null 저장
* 예외 타입/상태 코드 불일치
