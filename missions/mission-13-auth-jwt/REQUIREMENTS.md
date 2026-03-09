# REQUIREMENTS

## 기능 요구사항

### 회원가입

* `POST /auth/signup`
* `email` 형식 검증
* `password` 길이 8~30
* 중복 이메일 -> 409
* 성공 시 201

### 로그인

* `POST /auth/login`
* 이메일/비밀번호가 일치하면 200 + JWT 응답
* 인증 실패 시 401

### 보호 API

* `GET /me`
* `Authorization: Bearer <token>` 헤더 필수
* 토큰 누락/위조/만료 -> 401
* 인증 성공 시 현재 사용자 정보 반환

## 보안 요구사항

* 비밀번호 평문 저장 금지(해시 저장 필수)
* JWT에 만료 시간(`exp`) 포함
* 토큰 파싱/검증 실패를 명확히 구분해 401 처리

## 제약 사항

* 인증 처리는 필터 또는 Spring Security 체인으로 구현
* Controller에서 토큰 문자열 직접 파싱하는 방식은 지양
