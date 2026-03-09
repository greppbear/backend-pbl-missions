# TEST_SPEC

## 공개 테스트 범위

1. 회원 등록
* 정상 등록 시 id 자동 증가
* 등록 후 `count()` 증가

2. 입력 검증
* `name` null/blank 예외
* `email` null/blank 예외
* `email` 형식 오류 예외

3. 중복 이메일
* 동일 이메일 재등록 시 `IllegalStateException`

4. 조회
* `findById` 정상 조회
* 없는 id 조회 시 `NoSuchElementException`
* `id` null 조회 시 `IllegalArgumentException`

5. 목록
* `findAll` 등록 순서 보장
* 반환 리스트 외부 변경이 내부 상태에 영향 없음

6. 삭제
* 정상 삭제
* 없는 id 삭제 예외
* 삭제 후 재조회 예외

## Edge Case 범위

* 여러 명 등록 후 중간 id 삭제
* 삭제 후 신규 등록 시 id 재사용 금지
* 대소문자만 다른 이메일(`A@x.com`, `a@x.com`) 처리 일관성

## Hidden Test 카테고리

* id 생성 규칙 불일치
* 방어적 복사 누락
* 예외 타입 불일치
* 특정 순서에 의존한 하드코딩
