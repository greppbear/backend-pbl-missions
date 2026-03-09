# API_SPEC

## POST /todos

Request
```json
{
  "title": "Spring 공부"
}
```

Response 201
```json
{
  "id": 1,
  "title": "Spring 공부",
  "completed": false
}
```

Error 400
```json
{
  "code": "INVALID_INPUT",
  "message": "title must not be blank"
}
```

## GET /todos/{id}

Response 200
```json
{
  "id": 1,
  "title": "Spring 공부",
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

## GET /todos

Response 200
```json
[
  {
    "id": 1,
    "title": "Spring 공부",
    "completed": false
  }
]
```

## PATCH /todos/{id}/complete

Response 200
```json
{
  "id": 1,
  "title": "Spring 공부",
  "completed": true
}
```

Error 409
```json
{
  "code": "ALREADY_COMPLETED",
  "message": "todo already completed"
}
```
