# REQUIREMENTS

## 기능 요구사항

### 게시글 작성

* `POST /posts`
* `title` null/blank -> 400
* `content` null/blank -> 400
* 성공 시 201

### 게시글 단건 조회

* `GET /posts/{id}`
* 없으면 404
* 성공 시 200

### 게시글 목록 조회

* `GET /posts`
* `createdAt` 내림차순(최신순)
* 성공 시 200

### 게시글 수정

* `PUT /posts/{id}`
* 없으면 404
* `title`/`content` 검증 실패 -> 400
* 성공 시 200, `updatedAt` 갱신

### 게시글 삭제

* `DELETE /posts/{id}`
* 없으면 404
* 성공 시 204

## 아키텍처 요구사항

* 요청/응답 DTO를 사용한다.
* Controller에서 비즈니스 로직 직접 처리 금지
* Service 계층에서 생성/수정 시각 처리

## 제약 사항

* 저장소는 메모리 또는 JPA 중 선택 가능
* 응답/예외 JSON 구조를 일관되게 유지
