# REQUIREMENTS

## 기능 요구사항

### 회원가입

* `POST /members`
* `name`: null/blank 불가, 길이 1~20
* `email`: 유효한 이메일 형식
* `age`: 14~120
* 중복 이메일 -> 409
* 성공 시 201

### 회원 단건 조회

* `GET /members/{id}`
* 존재하지 않으면 404
* 성공 시 200

## 검증/예외 처리 요구사항

* 요청 DTO 검증에 `@Valid` 사용
* `@ControllerAdvice`로 예외를 공통 처리
* 상태 코드 매핑
  * 검증 실패 -> 400
  * 중복 이메일 -> 409
  * 회원 미존재 -> 404

## 에러 응답 규칙

모든 실패 응답은 아래 필드를 포함한다.

* `code`
* `message`
* `timestamp`

## 제약 사항

* Controller에서 수동 if 검증 위주 구현 금지
* 비즈니스 예외 클래스는 의미를 드러내도록 분리
