# API_SPEC

## POST /auth/signup

Request
```json
{
  "email": "user@example.com",
  "password": "password123"
}
```

Response 201
```json
{
  "id": 1,
  "email": "user@example.com"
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
  "email": "user@example.com",
  "password": "password123"
}
```

Response 200
```json
{
  "accessToken": "<jwt-token>",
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

`Authorization: Bearer <jwt-token>`

Response 200
```json
{
  "id": 1,
  "email": "user@example.com"
}
```
