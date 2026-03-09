# TEST_SPEC

## 공개 테스트 범위

1. 회원가입
* 정상 가입(201)
* name/email/age 검증 실패(400)
* 중복 이메일(409)

2. 회원 조회
* 단건 조회 성공(200)
* 미존재 회원 조회(404)

3. 공통 예외 처리
* `@ControllerAdvice`로 예외가 일관 처리되는지 검증
* 에러 응답 필드(`code`, `message`, `timestamp`) 존재 검증

## Edge Case 범위

* name 길이 경계값(1, 20, 21)
* age 경계값(14, 120, 범위 밖)
* email 형식 경계값

## Hidden Test 카테고리

* @Valid 누락
* 예외 상태 코드 매핑 오류
* timestamp 누락/형식 불일치
* 중복 검증 타이밍 오류
