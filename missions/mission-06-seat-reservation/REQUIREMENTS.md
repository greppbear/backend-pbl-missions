# REQUIREMENTS

## 구현 대상

`SeatReservationService` 클래스를 구현한다.

## 기능 요구사항

### 1. `addSeat(String seatNumber)`

규칙

* `seatNumber` null/blank -> `IllegalArgumentException`
* 동일 좌석 번호가 이미 존재하면 `IllegalStateException`
* 성공 시 좌석 추가

### 2. `reserve(String seatNumber, String reserver)`

규칙

* `seatNumber` null/blank 또는 `reserver` null/blank -> `IllegalArgumentException`
* 존재하지 않는 좌석 -> `NoSuchElementException`
* 이미 예약된 좌석 -> `IllegalStateException`
* 성공 시 예약 상태와 예약자 저장

### 3. `cancel(String seatNumber)`

규칙

* `seatNumber` null/blank -> `IllegalArgumentException`
* 존재하지 않는 좌석 -> `NoSuchElementException`
* 예약되지 않은 좌석 취소 -> `IllegalStateException`
* 성공 시 예약 상태 해제, 예약자 초기화

### 4. `getSeat(String seatNumber)`

규칙

* `seatNumber` null/blank -> `IllegalArgumentException`
* 존재하지 않는 좌석 -> `NoSuchElementException`
* 좌석 정보 반환

### 5. `getReservedCount()`

규칙

* 현재 예약된 좌석 수 반환

## 제약 사항

* Spring 사용 금지
* seatNumber 비교는 대소문자 구분한다.
