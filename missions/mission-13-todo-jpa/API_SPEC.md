# API_SPEC

Mission 07의 API와 동일한 endpoint/요청/응답 구조를 사용한다.

## POST /todos

Request
```json
{
  "title": "JPA 학습"
}
```

Response 201
```json
{
  "id": 1,
  "title": "JPA 학습",
  "completed": false
}
```

## GET /todos/{id}

Response 200
```json
{
  "id": 1,
  "title": "JPA 학습",
  "completed": false
}
```

Error 404
```json
{
  "code": "TODO_NOT_FOUND",
  "message": "todo not found"
}
```

## PATCH /todos/{id}/complete

Response 200
```json
{
  "id": 1,
  "title": "JPA 학습",
  "completed": true
}
```

추가 영속성 규칙

* 생성 후 재조회 시 DB에서 동일 데이터가 조회되어야 한다.
* 서버 재시작 후에도 기존 데이터가 유지되어야 한다.
