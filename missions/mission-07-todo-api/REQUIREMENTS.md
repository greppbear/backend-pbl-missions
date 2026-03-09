# REQUIREMENTS

## 기능 요구사항

### TODO 생성

* `POST /todos`
* `title` null/blank -> 400
* `title` 길이 1~100만 허용
* 성공 시 201, 생성된 TODO 반환

### TODO 단건 조회

* `GET /todos/{id}`
* 존재하지 않는 id -> 404
* 성공 시 200

### TODO 목록 조회

* `GET /todos`
* 등록 순서대로 반환
* 성공 시 200

### TODO 완료 처리

* `PATCH /todos/{id}/complete`
* 존재하지 않는 id -> 404
* 이미 완료된 TODO 재요청 -> 409
* 성공 시 200, `completed=true` 반환

## 검증/예외 규칙

* 입력 검증 실패는 400으로 통일
* 리소스 미존재는 404
* 상태 충돌(이미 완료)은 409

## 아키텍처 요구사항

* Controller / Service / Repository 계층 분리
* Controller는 Entity를 직접 반환하지 않고 DTO를 사용
* 비즈니스 로직은 Service 계층에 위치

## 제약 사항

* 저장소는 메모리 기반으로 구현
* 에러 응답은 JSON 형식으로 일관되게 제공
