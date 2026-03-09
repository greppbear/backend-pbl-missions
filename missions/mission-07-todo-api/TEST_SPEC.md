# TEST_SPEC

## 공개 테스트 범위

1. 기본 기능
* TODO 생성/단건 조회/목록 조회/완료 처리

2. 입력 검증
* `title` null/blank/길이 초과(101)

3. 예외 처리
* 없는 id 조회/완료 -> 404
* 이미 완료된 TODO 재완료 -> 409

4. 구조 검증
* Controller-Service-Repository 계층 분리
* DTO 사용 여부

## Edge Case 범위

* title 길이 경계값(1, 100)
* 빈 목록 조회

## Hidden Test 카테고리

* Controller에 비즈니스 로직 과다 집중
* Entity 직접 반환
* 에러 응답 포맷 불일치
* 상태 코드 오용
