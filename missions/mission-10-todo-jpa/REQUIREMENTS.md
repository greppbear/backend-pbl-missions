# REQUIREMENTS

## 구현 대상

Mission 07의 TODO API를 JPA 기반으로 마이그레이션한다.

## 기능 요구사항

### TODO 생성

* `POST /todos`
* `title` null/blank -> 400
* `title` 길이 1~100만 허용
* 성공 시 201, 생성된 TODO 반환
* 생성된 데이터는 DB에 저장되어야 함

### TODO 단건 조회

* `GET /todos/{id}`
* DB에서 조회
* 존재하지 않으면 404

### TODO 목록 조회

* `GET /todos`
* DB 저장 순서 기준으로 반환

### TODO 완료 처리

* `PATCH /todos/{id}/complete`
* 존재하지 않는 ID -> 404
* 이미 완료된 TODO 재완료 요청 -> 409
* 성공 시 completed=true로 DB에 반영

## 데이터 요구사항

* `id`는 DB auto increment
* `createdAt`은 생성 시점 자동 저장, null 불가
* `completed` 기본값 false

## 아키텍처 요구사항

* Entity와 API 응답 DTO를 분리한다.
* Repository는 Spring Data JPA를 사용한다.
* Controller는 영속성 구현 상세를 알지 않아야 한다.

## 제약 사항

* Mission 07의 API 계약(응답 구조/상태 코드)을 유지한다.
* OSIV 전제의 지연 로딩 의존 코드는 금지한다.
