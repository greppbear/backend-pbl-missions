# API_SPEC

## POST /auth/signup

Request
```json
{
  "email": "dev.user@example.com",
  "password": "S3cure!Pass2026"
}
```

Response 201
```json
{
  "id": 1,
  "email": "dev.user@example.com"
}
```

Error 409
```json
{
  "code": "DUPLICATE_EMAIL",
  "message": "email already exists"
}
```

## POST /auth/login

Request
```json
{
  "email": "dev.user@example.com",
  "password": "S3cure!Pass2026"
}
```

Response 200
```json
{
  "accessToken": "eyJhbGciOiJIUzI1NiJ9.<payload>.<signature>",
  "tokenType": "Bearer",
  "expiresIn": 3600
}
```

Error 401
```json
{
  "code": "UNAUTHORIZED",
  "message": "invalid credentials"
}
```

## GET /me

Header

`Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.<payload>.<signature>`

Response 200
```json
{
  "id": 1,
  "email": "dev.user@example.com"
}
```
