# REQUIREMENTS

## 구현 대상

다음 구성요소를 구현한다.

* `DiscountPolicy` 인터페이스
* `FixedAmountDiscountPolicy`
* `RateDiscountPolicy`
* `OrderCalculator`

## 기능 요구사항

### 1. `DiscountPolicy`

* 메서드: `int discount(int originalAmount)`

### 2. `FixedAmountDiscountPolicy(int discountAmount)`

규칙

* 생성자 인자 `discountAmount < 0` -> `IllegalArgumentException`
* 할인 금액은 고정값
* 최종 할인 결과는 원금액을 초과할 수 없음

예시

* 원금액 10000, 정액 3000 -> 할인 3000
* 원금액 1000, 정액 3000 -> 할인 1000

### 3. `RateDiscountPolicy(int ratePercent)`

규칙

* `ratePercent`는 0~100 범위, 아니면 `IllegalArgumentException`
* 할인 금액 = `originalAmount * ratePercent / 100` (정수 나눗셈)

### 4. `OrderCalculator(DiscountPolicy policy)`

규칙

* `policy`가 null이면 `IllegalArgumentException`
* `calculateFinalAmount(int originalAmount)` 제공
* `originalAmount < 0`이면 `IllegalArgumentException`
* 최종 결제 금액 = `originalAmount - discount`

## 공통 제약

* 모든 금액 단위는 원(정수)이다.
* 최종 결제 금액은 음수가 될 수 없다.
* Spring 사용 금지
