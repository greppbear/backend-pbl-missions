# REQUIREMENTS

## 구현 대상

`MemberRegistry` 클래스를 구현한다.

## 데이터 모델

`Member` 클래스는 다음 필드를 가진다.

* `Long id`
* `String name`
* `String email`

## 기능 요구사항

### 1. `register(String name, String email)`

규칙

* `name`이 `null` 또는 blank이면 `IllegalArgumentException`을 던진다.
* `email`이 `null` 또는 blank이면 `IllegalArgumentException`을 던진다.
* `email` 형식은 `@`를 1개 이상 포함해야 한다.
* 이미 등록된 `email`이면 `IllegalStateException`을 던진다.
* 등록 성공 시 생성된 `Member`를 반환한다.
* `id`는 1부터 시작하여 등록 순서대로 1씩 증가한다.

### 2. `findById(Long id)`

규칙

* `id`가 `null`이면 `IllegalArgumentException`을 던진다.
* 존재하지 않는 `id`면 `NoSuchElementException`을 던진다.
* 존재하면 해당 `Member`를 반환한다.

### 3. `findAll()`

규칙

* 등록 순서를 유지한 회원 목록을 반환한다.
* 반환 리스트의 수정이 내부 저장소에 영향을 주면 안 된다.

### 4. `deleteById(Long id)`

규칙

* `id`가 `null`이면 `IllegalArgumentException`을 던진다.
* 존재하지 않는 `id`면 `NoSuchElementException`을 던진다.
* 삭제 성공 시 반환값은 없다.

### 5. `count()`

규칙

* 현재 등록된 회원 수를 `int`로 반환한다.

## 제약 사항

* Spring 사용 금지
* 메모리 기반 저장소 사용
* 메서드 시그니처 변경 금지
