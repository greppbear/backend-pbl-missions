# API Spec

## POST /promotions

### Request
```json
{
  "name": "spring promo",
  "discountPercent": 10,
  "discountAmount": null,
  "startDate": "2026-04-01",
  "endDate": "2026-04-30"
}
```

### Success Response
- `201 Created`
