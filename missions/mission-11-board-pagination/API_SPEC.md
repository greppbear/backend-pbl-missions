# API_SPEC

## GET /posts

Query Parameters

* `page` (optional, default: `0`)
* `size` (optional, default: `10`)
* `sort` (optional, default: `createdAt,desc`)

### Response 200

```json
{
  "content": [
    {
      "id": 11,
      "title": "title",
      "content": "content",
      "createdAt": "2026-03-06T10:00:00"
    }
  ],
  "page": 0,
  "size": 10,
  "totalElements": 42,
  "totalPages": 5,
  "hasNext": true
}
```

### Error 400

```json
{
  "code": "INVALID_PAGINATION",
  "message": "size must be between 1 and 50"
}
```

```json
{
  "code": "INVALID_SORT",
  "message": "sort must be createdAt,asc or createdAt,desc"
}
```
