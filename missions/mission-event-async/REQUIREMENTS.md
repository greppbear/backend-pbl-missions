# REQUIREMENTS

## 기능 요구사항

### 주문 생성

* `POST /orders`
* `productName` null/blank -> 400
* `quantity` 1 이상만 허용
* 성공 시 201
* 주문 저장 후 `OrderCreatedEvent`를 발행한다.

### 주문 조회

* `GET /orders/{id}`
* 존재하지 않으면 404
* 성공 시 200

### 알림 목록 조회

* `GET /notifications`
* 비동기 리스너가 생성한 알림 전체 반환
* 성공 시 200

### 감사 로그 목록 조회

* `GET /audit-logs`
* 비동기 리스너가 기록한 감사 로그 전체 반환
* 성공 시 200

## 이벤트/비동기 요구사항

* 주문 생성 시 `OrderCreatedEvent`를 발행한다.
* `NotificationListener`가 이벤트를 비동기 수신하여 알림을 생성한다.
* `AuditLogListener`가 이벤트를 비동기 수신하여 감사 로그를 기록한다.
* 리스너는 @Async + @EventListener를 조합하여 비동기로 동작한다.
* @EnableAsync를 설정해 비동기 실행을 활성화한다.

## 예외 처리 규칙

* 존재하지 않는 주문 -> 404
* 잘못된 입력 -> 400

## 제약 사항

* 주문 생성 응답은 이벤트 처리 완료를 기다리지 않아야 한다.
* Controller에서 이벤트를 직접 발행하지 않는다. (Service에서 발행)
* 리스너에서 예외가 발생해도 주문 응답에 영향을 주지 않는다.
