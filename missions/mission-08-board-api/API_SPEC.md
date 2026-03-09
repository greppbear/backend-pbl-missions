# API_SPEC

## POST /posts

Request
```json
{
  "title": "공지",
  "content": "스터디 일정 안내"
}
```

Response 201
```json
{
  "id": 1,
  "title": "공지",
  "content": "스터디 일정 안내",
  "createdAt": "2026-03-06T10:00:00",
  "updatedAt": "2026-03-06T10:00:00"
}
```

## GET /posts/{id}

Response 200
```json
{
  "id": 1,
  "title": "공지",
  "content": "스터디 일정 안내",
  "createdAt": "2026-03-06T10:00:00",
  "updatedAt": "2026-03-06T10:00:00"
}
```

Error 404
```json
{
  "code": "POST_NOT_FOUND",
  "message": "post not found"
}
```

## GET /posts

Response 200
```json
[
  {
    "id": 2,
    "title": "최신 글",
    "content": "content",
    "createdAt": "2026-03-06T11:00:00",
    "updatedAt": "2026-03-06T11:00:00"
  },
  {
    "id": 1,
    "title": "이전 글",
    "content": "content",
    "createdAt": "2026-03-06T10:00:00",
    "updatedAt": "2026-03-06T10:00:00"
  }
]
```

## PUT /posts/{id}

Request
```json
{
  "title": "수정 공지",
  "content": "시간 변경 안내"
}
```

Response 200
```json
{
  "id": 1,
  "title": "수정 공지",
  "content": "시간 변경 안내",
  "createdAt": "2026-03-06T10:00:00",
  "updatedAt": "2026-03-06T11:00:00"
}
```

## DELETE /posts/{id}

Response 204 (본문 없음)
