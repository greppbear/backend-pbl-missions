# API_SPEC

## POST /products

Request
```json
{
  "name": "keyboard",
  "price": 50000
}
```

Response 201
```json
{
  "id": 1,
  "name": "keyboard",
  "price": 50000
}
```

## POST /orders

Request
```json
{
  "orderItems": [
    { "productId": 1, "quantity": 2 },
    { "productId": 2, "quantity": 1 }
  ]
}
```

Response 201
```json
{
  "id": 10,
  "totalPrice": 130000,
  "items": [
    { "productId": 1, "quantity": 2, "unitPrice": 50000, "linePrice": 100000 },
    { "productId": 2, "quantity": 1, "unitPrice": 30000, "linePrice": 30000 }
  ]
}
```

Error 404
```json
{
  "code": "PRODUCT_NOT_FOUND",
  "message": "product not found"
}
```
