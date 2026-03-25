# REQUIREMENTS

## 기능 요구사항

### 강의 등록

* `POST /courses`
* `name` null/blank -> 400
* `capacity`는 1 이상
* 성공 시 201

### 수강신청

* `POST /courses/{courseId}/enrollments`
* `studentId` 필수
* 동일 학생의 동일 강의 중복 신청 -> 409
* 정원 초과 신청 -> 409
* 성공 시 201

### 수강신청 취소

* `DELETE /courses/{courseId}/enrollments/{studentId}`
* 신청 내역이 없으면 404
* 성공 시 204

### 신청 인원 조회

* `GET /courses/{courseId}`
* 현재 `enrolledCount` 반환

## 동시성/정합성 요구사항

* 동시 요청에서도 `enrolledCount <= capacity`를 보장
* 신청 성공 건수와 `enrolledCount`가 일치해야 함
* 취소 후 `enrolledCount`가 정확히 감소해야 함

## 제약 사항

* 비관적 락/낙관적 락/원자적 업데이트 중 하나를 명시적으로 적용
* 동시성 제어 없는 단순 조회 후 저장 방식은 금지
