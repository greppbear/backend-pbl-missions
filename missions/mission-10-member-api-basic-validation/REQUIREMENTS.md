# Requirements

1. `POST /members`는 회원가입 요청을 처리한다.
2. `name`은 blank일 수 없다.
3. `email`은 blank일 수 없고 올바른 이메일 형식이어야 한다.
4. `age`는 14세 이상 120세 이하이어야 한다.
5. 동일한 이메일로 중복 회원가입할 수 없다.
6. validation 실패는 `400 Bad Request`를 반환한다.
7. 중복 이메일은 `409 Conflict`를 반환한다.
