# API_SPEC

## POST /products

Request
```json
{
  "name": "무선 마우스",
  "price": 25000
}
```

Response 201
```json
{
  "id": 1,
  "name": "무선 마우스",
  "price": 25000
}
```

Error 400
```json
{
  "code": "BAD_REQUEST",
  "message": "invalid input"
}
```

## GET /products/{id}

Response 200
```json
{
  "id": 1,
  "name": "무선 마우스",
  "price": 25000
}
```

Error 404
```json
{
  "code": "PRODUCT_NOT_FOUND",
  "message": "product not found"
}
```

## PUT /products/{id}

Request
```json
{
  "name": "기계식 키보드",
  "price": 89000
}
```

Response 200
```json
{
  "id": 1,
  "name": "기계식 키보드",
  "price": 89000
}
```

Error 404
```json
{
  "code": "PRODUCT_NOT_FOUND",
  "message": "product not found"
}
```

## DELETE /products/{id}

Response 204 (본문 없음)

Error 404
```json
{
  "code": "PRODUCT_NOT_FOUND",
  "message": "product not found"
}
```
