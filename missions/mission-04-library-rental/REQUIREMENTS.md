# REQUIREMENTS

## 구현 대상

`LibraryService` 클래스를 구현한다.

## 기능 요구사항

### 1. `registerBook(String title)`

규칙

* `title` null/blank -> `IllegalArgumentException`
* 등록 성공 시 `Book` 반환
* `id`는 1부터 1씩 증가

### 2. `rentBook(Long bookId, String renter)`

규칙

* `bookId` null 또는 `renter` null/blank -> `IllegalArgumentException`
* 존재하지 않는 도서 -> `NoSuchElementException`
* 이미 대출 중인 도서 -> `IllegalStateException`
* 성공 시 도서를 대출 상태로 변경하고 대출자 저장

### 3. `returnBook(Long bookId)`

규칙

* `bookId` null -> `IllegalArgumentException`
* 존재하지 않는 도서 -> `NoSuchElementException`
* 대출 중이 아닌 도서 반납 요청 -> `IllegalStateException`
* 성공 시 대출 상태 해제, 대출자 정보 초기화

### 4. `getBook(Long bookId)`

규칙

* `bookId` null -> `IllegalArgumentException`
* 존재하지 않는 도서 -> `NoSuchElementException`
* 해당 도서 반환

### 5. `getAllBooks()`

규칙

* 등록 순서대로 전체 도서 목록 반환

## 제약 사항

* Spring 사용 금지
* 도메인 상태 변경은 `LibraryService`의 공개 메서드로만 수행
