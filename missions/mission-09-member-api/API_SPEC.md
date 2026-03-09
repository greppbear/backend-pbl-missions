# API_SPEC

## POST /members

Request
```json
{
  "name": "Kim",
  "email": "kim@example.com",
  "age": 25
}
```

Response 201
```json
{
  "id": 1,
  "name": "Kim",
  "email": "kim@example.com",
  "age": 25
}
```

Error 400
```json
{
  "code": "INVALID_INPUT",
  "message": "email must be a well-formed email address",
  "timestamp": "2026-03-06T10:00:00"
}
```

Error 409
```json
{
  "code": "DUPLICATE_EMAIL",
  "message": "email already exists",
  "timestamp": "2026-03-06T10:00:00"
}
```

## GET /members/{id}

Response 200
```json
{
  "id": 1,
  "name": "Kim",
  "email": "kim@example.com",
  "age": 25
}
```

Error 404
```json
{
  "code": "MEMBER_NOT_FOUND",
  "message": "member not found",
  "timestamp": "2026-03-06T10:00:00"
}
```
