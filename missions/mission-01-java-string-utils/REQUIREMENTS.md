# REQUIREMENTS

## 구현 대상

`StringUtils` 클래스를 구현한다.

### 클래스 규칙

* 클래스명은 `StringUtils` 여야 한다.
* `src/main/java/StringUtils.java`는 starter와 동일하게 **package 선언 없이** 작성해야 한다.
* 클래스는 `final` 이어야 한다.
* 인스턴스 생성을 막기 위해 기본 생성자는 `private` 이어야 한다.
* 아래 메서드는 모두 `public static` 으로 제공해야 한다.

## 기능 요구사항

### 1. `normalizeSpaces(String input)`

문자열의 공백을 정규화하여 반환한다.

규칙

* `input`이 `null`이면 `IllegalArgumentException`을 던진다.
* 앞/뒤 공백은 제거한다.
* 중간의 연속 공백(스페이스, 탭, 개행 포함)은 1개의 스페이스(`" "`)로 치환한다.
* 정규화 결과가 비어 있으면 빈 문자열(`""`)을 반환한다.

예시

* `"  hello   world  "` -> `"hello world"`
* `"a\tb\n c"` -> `"a b c"`
* `"   "` -> `""`

### 2. `reverse(String input)`

문자열을 역순으로 반환한다.

규칙

* `input`이 `null`이면 `IllegalArgumentException`을 던진다.
* 빈 문자열은 빈 문자열 그대로 반환한다.
* 공백/기호를 포함한 모든 문자를 위치 기준으로 뒤집는다.

예시

* `"abc"` -> `"cba"`
* `"a b"` -> `"b a"`
* `""` -> `""`

### 3. `isPalindrome(String input)`

문자열이 회문이면 `true`, 아니면 `false`를 반환한다.

회문 판정 규칙

* `input`이 `null`이면 `IllegalArgumentException`을 던진다.
* 대소문자는 구분하지 않는다.
* 모든 공백 문자는 무시한다.
* 공백 제거 후 길이가 0이면 회문으로 간주한다.

예시

* `"level"` -> `true`
* `"LeVel"` -> `true`
* `"nurses run"` -> `true`
* `"hello"` -> `false`
* `"   "` -> `true`

### 4. `countWords(String input)`

문자열의 단어 개수를 반환한다.

규칙

* `input`이 `null`이면 `IllegalArgumentException`을 던진다.
* 단어 구분자는 공백(스페이스, 탭, 개행 등) 1개 이상이다.
* 앞/뒤 공백은 단어 수에 영향을 주지 않는다.
* 공백만 있는 문자열이면 `0`을 반환한다.

예시

* `"hello world"` -> `2`
* `"  one   two three  "` -> `3`
* `""` -> `0`
* `"\n\t"` -> `0`

## 제약 사항

* Java만 사용한다. (Spring 사용 금지)
* 메서드 시그니처(이름, 파라미터, 반환 타입)는 변경할 수 없다.
* 표준 라이브러리 사용은 허용한다.
