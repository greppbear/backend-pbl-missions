# API_SPEC

## POST /orders

Request
```json
{
  "productName": "노트북",
  "quantity": 2
}
```

Response 201
```json
{
  "id": 1,
  "productName": "노트북",
  "quantity": 2,
  "status": "CREATED"
}
```

Error 400
```json
{
  "code": "BAD_REQUEST",
  "message": "invalid input"
}
```

## GET /orders/{id}

Response 200
```json
{
  "id": 1,
  "productName": "노트북",
  "quantity": 2,
  "status": "CREATED"
}
```

Error 404
```json
{
  "code": "ORDER_NOT_FOUND",
  "message": "order not found"
}
```

## GET /notifications

Response 200
```json
[
  {
    "id": 1,
    "orderId": 1,
    "message": "주문이 생성되었습니다: 노트북 x 2",
    "createdAt": "2025-01-01T12:00:00Z"
  }
]
```

## GET /audit-logs

Response 200
```json
[
  {
    "id": 1,
    "action": "ORDER_CREATED",
    "orderId": 1,
    "detail": "주문 ID: 1, 상품: 노트북, 수량: 2",
    "createdAt": "2025-01-01T12:00:00Z"
  }
]
```
