# Requirements

## 기능 요구사항

1. validation 실패는 공통 오류 응답 포맷을 사용한다.
2. 중복 이메일 오류는 `409 Conflict`와 공통 오류 응답 포맷을 사용한다.
3. 게시글 미존재 오류는 `404 Not Found`와 공통 오류 응답 포맷을 사용한다.
4. 공통 오류 응답에는 `code`, `message`, `timestamp`를 포함한다.
5. validation 실패에는 `fieldErrors`를 포함한다.

## 상태 코드 규칙

1. validation 실패는 `400 Bad Request`
2. 중복 이메일은 `409 Conflict`
3. 리소스 미존재는 `404 Not Found`

## 설계 규칙

1. Controller마다 다른 에러 DTO를 만들지 않는다.
2. `@ControllerAdvice` 기반 공통 처리기를 사용한다.
3. raw exception message를 그대로 노출하지 않는다.
