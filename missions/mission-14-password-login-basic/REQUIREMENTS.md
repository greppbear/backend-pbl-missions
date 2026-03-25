# Requirements

1. `POST /users/signup`은 이메일과 비밀번호를 받아 사용자를 등록한다.
2. 저장되는 비밀번호는 raw 문자열이 아니라 인코딩된 값이어야 한다.
3. `POST /users/login`은 이메일과 비밀번호를 받아 로그인 검증을 수행한다.
4. 잘못된 비밀번호는 `401 Unauthorized`를 반환한다.
5. 중복 이메일은 `409 Conflict`를 반환한다.
