# API Spec

## POST /members

### Request
```json
{
  "name": "kim",
  "email": "kim@test.com",
  "age": 20
}
```

### Success Response
- `201 Created`

### Error Responses
- `400 Bad Request`
- `409 Conflict`
