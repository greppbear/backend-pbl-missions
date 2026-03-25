# REQUIREMENTS

## 기능 요구사항

### 상품 등록

* `POST /products`
* `name` null/blank -> 400
* `price` 0 이상만 허용
* 성공 시 201

### 상품 조회

* `GET /products/{id}`
* 존재하지 않으면 404
* 성공 시 200
* **캐시 적용**: 동일 상품 반복 조회 시 저장소에 접근하지 않는다.

### 상품 수정

* `PUT /products/{id}`
* 존재하지 않으면 404
* `name` null/blank -> 400
* `price` 음수 -> 400
* 성공 시 200
* **캐시 무효화**: 수정 후 해당 상품의 캐시를 제거한다.

### 상품 삭제

* `DELETE /products/{id}`
* 존재하지 않으면 404
* 성공 시 204
* **캐시 무효화**: 삭제 후 해당 상품의 캐시를 제거한다.

## 캐시 요구사항

* Spring Cache 추상화 사용 (@EnableCaching 필수)
* 캐시 이름: `products`
* 조회 시 @Cacheable 적용
* 수정/삭제 시 @CacheEvict 적용
* 캐시 키는 상품 ID 기준

## 예외 처리 규칙

* 존재하지 않는 상품 -> 404
* 잘못된 입력 -> 400

## 제약 사항

* Controller에서 캐시를 직접 조작하지 않는다.
* 수동 캐시 관리(CacheManager 직접 호출)보다 선언적 캐시(@Cacheable 등) 사용을 권장한다.
