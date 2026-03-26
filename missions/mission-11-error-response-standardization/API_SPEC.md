# API Spec

## Validation Failure Example

```json
{
  "code": "VALIDATION_ERROR",
  "message": "입력값을 확인해주세요.",
  "timestamp": "2026-03-25T09:00:00Z",
  "fieldErrors": [
    {
      "field": "email",
      "reason": "올바른 이메일 형식이어야 합니다."
    }
  ]
}
```

## Duplicate Email Example

```json
{
  "code": "DUPLICATE_EMAIL",
  "message": "email already exists",
  "timestamp": "2026-03-25T09:00:00Z"
}
```

## Not Found Example

```json
{
  "code": "POST_NOT_FOUND",
  "message": "post not found",
  "timestamp": "2026-03-25T09:00:00Z"
}
```
