# REQUIREMENTS

## 기능 요구사항

### 상품 등록

* `POST /products`
* `name` null/blank -> 400
* `price <= 0` -> 400
* 성공 시 201

### 주문 생성

* `POST /orders`
* 요청 `orderItems`는 1개 이상 필수
* 각 `quantity`는 1 이상
* 존재하지 않는 `productId` 포함 시 404
* 성공 시 201, 주문 id와 totalPrice 반환

### 주문 조회

* `GET /orders/{id}`
* 주문 헤더 + 주문 항목 + 상품 정보 반환
* 존재하지 않으면 404

## 도메인 규칙

* `linePrice = unitPrice * quantity`
* `totalPrice = sum(linePrice)`
* `totalPrice`는 주문 생성 시 계산되어 저장되어야 한다.

## 아키텍처/트랜잭션 규칙

* 주문 생성은 하나의 트랜잭션으로 처리한다.
* 연관관계를 통해 주문 조회가 가능해야 한다.
* 조회 시 총액을 재계산하지 않고 저장값을 반환한다.
