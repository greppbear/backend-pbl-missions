# REQUIREMENTS

## 구현 대상

`AttendanceManager` 클래스를 구현한다.

## 파일 형식

저장 파일은 UTF-8 텍스트이며 한 줄에 한 건을 저장한다.

형식

`date,memberEmail,present`

예시

`2026-03-01,user1@example.com,true`

## 기능 요구사항

### 1. `markAttendance(LocalDate date, String memberEmail, boolean present)`

규칙

* `date`가 `null`이면 `IllegalArgumentException`
* `memberEmail`이 `null` 또는 blank이면 `IllegalArgumentException`
* 같은 `date + memberEmail` 조합이 이미 존재하면 기존 값을 덮어쓴다.

### 2. `isPresent(LocalDate date, String memberEmail)`

규칙

* 입력 검증은 `markAttendance`와 동일
* 기록이 없으면 `false`를 반환한다.

### 3. `save(Path filePath)`

규칙

* `filePath`가 `null`이면 `IllegalArgumentException`
* 상위 디렉토리가 없으면 생성한다.
* 현재 메모리 데이터를 파일에 전체 저장(덮어쓰기)한다.

### 4. `load(Path filePath)`

규칙

* `filePath`가 `null`이면 `IllegalArgumentException`
* 파일이 없으면 빈 상태로 초기화하고 예외를 던지지 않는다.
* 파일 형식이 잘못된 줄이 하나라도 있으면 `IllegalArgumentException`
* 정상 파일이면 기존 메모리 상태를 지우고 파일 내용으로 교체한다.

## 형식 검증 규칙

* 컬럼 수는 정확히 3개여야 한다.
* date는 `yyyy-MM-dd` 파싱 가능해야 한다.
* email은 blank 불가
* present는 `true` 또는 `false`만 허용한다.

## 제약 사항

* Spring 사용 금지
* 외부 라이브러리 사용 금지
