# API_SPEC

## POST /courses

Request
```json
{
  "name": "Spring Advanced",
  "capacity": 30
}
```

Response 201
```json
{
  "id": 1,
  "name": "Spring Advanced",
  "capacity": 30,
  "enrolledCount": 0
}
```

## POST /courses/{courseId}/enrollments

Request
```json
{
  "studentId": 101
}
```

Response 201
```json
{
  "courseId": 1,
  "studentId": 101,
  "status": "ENROLLED"
}
```

Error 409
```json
{
  "code": "COURSE_FULL",
  "message": "course capacity exceeded"
}
```

```json
{
  "code": "DUPLICATE_ENROLLMENT",
  "message": "already enrolled"
}
```

## DELETE /courses/{courseId}/enrollments/{studentId}

Response 204 (본문 없음)
