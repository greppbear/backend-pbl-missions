# API_SPEC

## POST /products

Request
```json
{
  "name": "mouse",
  "stock": 10
}
```

Response 201
```json
{
  "id": 1,
  "name": "mouse",
  "stock": 10
}
```

## POST /orders

Request
```json
{
  "items": [
    { "productId": 1, "quantity": 3 },
    { "productId": 2, "quantity": 2 }
  ]
}
```

Response 201
```json
{
  "orderId": 100,
  "status": "CREATED"
}
```

Error 404
```json
{
  "code": "PRODUCT_NOT_FOUND",
  "message": "product not found"
}
```

Error 409
```json
{
  "code": "INSUFFICIENT_STOCK",
  "message": "insufficient stock"
}
```
