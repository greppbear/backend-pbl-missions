# API Spec

## GET /posts

### Response 200
```json
[
  {
    "id": 1,
    "title": "DTO boundary intro",
    "authorName": "alice",
    "createdAt": "2026-03-25T09:00:00Z"
  }
]
```

## GET /posts/{id}

### Response 200
```json
{
  "id": 1,
  "title": "DTO boundary intro",
  "content": "Entity should not leak into API responses.",
  "authorName": "alice",
  "createdAt": "2026-03-25T09:00:00Z"
}
```

### Response 404
```json
{
  "code": "POST_NOT_FOUND",
  "message": "post not found"
}
```
