# Test Spec

## public test에서 보는 것
- 비밀번호가 인코딩되어 저장되는지
- 로그인 성공/실패가 정확한지
- 중복 이메일을 거부하는지

## hidden test에서 추가로 볼 것
- `PasswordEncoder.matches()`를 사용하는지
- 응답에 password가 노출되지 않는지
- 회원가입 직후 로그인 흐름이 일관적인지
