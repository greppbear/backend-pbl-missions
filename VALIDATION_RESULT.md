# Validation Result

이 문서는 `backend-pbl-missions`에서
학습 흐름 기준으로 재배치한 신규 기본 트랙 미션들을
실제로 Docker public test까지 돌려 본 결과를 정리합니다.

대상 미션:
- `mission-09-dto-mapping-boundary`
- `mission-10-member-api-basic-validation`
- `mission-11-error-response-standardization`
- `mission-12-custom-validation-annotation`
- `mission-14-password-login-basic`
- `mission-16-openapi-documentation-basic`

## 왜 이 순서가 자연스러운가

### Mission 09 — DTO Mapping Boundary
`mission-08-board-api` 직후에 두면,
학생이 CRUD API를 막 만든 시점에서 바로 API 경계와 DTO 설계를 배우게 됩니다.
이 시점이 가장 교육 효과가 큽니다.

### Mission 10 — Member API + Basic Validation
DTO 경계를 배운 직후에 기본 입력 검증을 붙이면,
학생이 “요청을 받는 것”과 “요청을 신뢰하지 않는 것”을 함께 배우게 됩니다.
이 시점에서 `@Valid`, `@Email`, `@Min` 같은 가장 기본적인 규칙을 먼저 익히는 게 좋습니다.

### Mission 11 — Error Response Standardization
기본 validation이 들어간 회원 API 다음에 두면,
학생이 “입력 검증이 된다”에서 멈추지 않고
“실패 응답도 계약이다”라는 감각으로 자연스럽게 넘어갈 수 있습니다.

### Mission 12 — Custom Validation Annotation
필드 단위 validation을 한 번 경험한 다음에는,
“필드 조합 규칙”과 “객체 전체 규칙”으로 자연스럽게 확장하는 게 좋습니다.
이 미션은 그 다리 역할을 합니다.

### Mission 14 — Password Login Basic
JWT로 가기 전에 비밀번호 저장과 검증 자체를 먼저 분리해서 배우게 하면,
학생이 인증을 더 안정적으로 이해할 수 있습니다.

### Mission 16 — OpenAPI Documentation Basic
인증 흐름까지 한 번 다뤄본 뒤,
문서화도 API 품질의 일부라는 감각을 심어주기에 좋은 위치입니다.

## 실제 실행 결과

### mission-09-dto-mapping-boundary
실행 명령:

```bash
cd missions/mission-09-dto-mapping-boundary/starter
../run-in-docker.sh test
```

결과:
- Public Tests: passed=1, failed=2

실패한 테스트:
- `listReturnsSummaryDtoWithoutInternalFields()`
- `detailReturnsDetailDtoWithAuthorName()`

통과한 테스트:
- `missingPostReturns404()`

해석:
- starter는 현재 의도적으로 내부 필드(`authorEmail`, `internalNote`)를 노출하고 있습니다.
- 학생은 이 미션에서 목록/상세 DTO를 분리하고,
  내부 모델을 그대로 응답하지 않도록 리팩터링해야 합니다.
- 즉, “CRUD는 되지만 API 계약은 아직 정리되지 않은 상태”를 잘 보여주는 starter입니다.

### mission-10-member-api-basic-validation
실행 명령:

```bash
cd missions/mission-10-member-api-basic-validation/starter
../run-in-docker.sh test
```

결과:
- Public Tests: passed=1, failed=2

실패한 테스트:
- `signupRejectsInvalidEmail()`
- `signupRejectsTooYoungAge()`

통과한 테스트:
- `duplicateEmailReturnsConflict()`

해석:
- starter는 현재 Controller에 `@Valid`를 연결하지 않아,
  잘못된 요청도 그대로 `201 Created`로 통과합니다.
- 반면 중복 이메일 같은 도메인 충돌은 이미 처리하고 있어서,
  학생은 “도메인 규칙”과 “입력 검증”이 서로 다른 책임이라는 점을 배우게 됩니다.
- 즉, “회원가입 API는 돌아가지만 요청 검증이 빠진 상태”를 잘 보여주는 starter입니다.

### mission-11-error-response-standardization
실행 명령:

```bash
cd missions/mission-11-error-response-standardization/starter
../run-in-docker.sh test
```

결과:
- Public Tests: passed=2, failed=1

실패한 테스트:
- `validationFailureUsesStandardErrorShape()`

통과한 테스트:
- `duplicateEmailReturnsConflictWithCode()`
- `missingPostUsesSameErrorContract()`

해석:
- starter는 도메인 예외는 공통 포맷으로 처리하지만,
  validation 실패는 아직 기본 Spring 오류 응답에 의존하고 있습니다.
- 학생은 `MethodArgumentNotValidException`까지 공통 계약에 포함시키면서
  `fieldErrors` 구조를 완성해야 합니다.
- 즉, “도메인 예외는 어느 정도 정리됐지만 validation 계약은 비어 있는 상태”를 잘 보여줍니다.

### mission-12-custom-validation-annotation
실행 명령:

```bash
cd missions/mission-12-custom-validation-annotation/starter
../run-in-docker.sh test
```

결과:
- Public Tests: passed=1, failed=3

실패한 테스트:
- `rejectsPercentAndAmountTogether()`
- `rejectsWhenNoDiscountProvided()`
- `rejectsWhenStartDateIsAfterEndDate()`

통과한 테스트:
- `acceptsValidPromotion()`

해석:
- starter는 정상 요청은 처리하지만,
  객체 전체 규칙은 아직 검증하지 않습니다.
- 학생은 이 미션에서 커스텀 애너테이션과 `ConstraintValidator`를 써서
  단일 필드가 아닌 “조합 규칙”을 검증하게 됩니다.
- 즉, “필드 validation은 이해했지만 객체 규칙은 아직 비어 있는 상태”를 잘 보여주는 starter입니다.

### mission-14-password-login-basic
실행 명령:

```bash
cd missions/mission-14-password-login-basic/starter
../run-in-docker.sh test
```

결과:
- Public Tests: passed=2, failed=1

실패한 테스트:
- `signupStoresEncodedPassword()`

통과한 테스트:
- `duplicateEmailReturnsConflict()`
- `loginRejectsWrongPassword()`

해석:
- starter는 로그인 흐름과 중복 이메일 처리까지는 어느 정도 되어 있지만,
  비밀번호를 raw 문자열로 저장합니다.
- 학생은 이 미션에서 `PasswordEncoder`를 실제 저장 흐름에 연결하면서
  “인증은 토큰 이전에 비밀번호 저장부터 시작된다”는 점을 배우게 됩니다.
- 즉, “로그인 API는 있지만 보안 기본기가 비어 있는 상태”를 잘 보여줍니다.

### mission-16-openapi-documentation-basic
실행 명령:

```bash
cd missions/mission-16-openapi-documentation-basic/starter
../run-in-docker.sh test
```

결과:
- Public Tests: passed=2, failed=1

실패한 테스트:
- `protectedEndpointDeclaresSecurityRequirement()`

통과한 테스트:
- `openApiDocsEndpointIsAvailable()`
- `docsContainCorePaths()`

해석:
- starter는 OpenAPI 문서 엔드포인트를 노출하고 기본 경로도 문서화하지만,
  보호된 API의 security requirement까지는 문서화하지 않습니다.
- 학생은 이 미션에서 “구현이 보호되어 있는 것”과
  “문서가 그 보호 계약을 설명하는 것”이 다르다는 점을 배우게 됩니다.
- 즉, “문서는 보이지만 계약 설명은 아직 부족한 상태”를 잘 보여주는 starter입니다.

## 학습 흐름 관점 평가

이번 검증 결과만 놓고 보면,
새 순서는 학생 관점에서 꽤 자연스럽습니다.

1. `mission-08-board-api`
2. `mission-09-dto-mapping-boundary`
3. `mission-10-member-api-basic-validation`
4. `mission-11-error-response-standardization`
5. `mission-12-custom-validation-annotation`
6. `mission-13-todo-jpa`
7. `mission-14-password-login-basic`
8. `mission-15-auth-jwt`
9. `mission-16-openapi-documentation-basic`

이 흐름의 장점:
- 학생이 먼저 CRUD를 만든다.
- 그 다음 “응답 구조는 계약이다”를 배운다.
- validation이 들어간 뒤 “실패 응답도 계약이다”를 배운다.
- 그 다음 필드 조합 규칙, 비밀번호 저장, 문서화로 자연스럽게 확장된다.
- 그래서 JWT, JPA, 트랜잭션 같은 더 무거운 주제로 가기 전에
  API 기본기를 더 단단히 다질 수 있다.

## 현재 검증된 starter 품질에 대한 판단

- `mission-09`는 “엔티티 노출을 막는 DTO 분리”라는 핵심 학습 포인트가 분명합니다.
- `mission-10`은 “검증이 빠지면 API는 쉽게 통과해버린다”는 점을 잘 드러냅니다.
- `mission-11`은 “실패 응답도 계약”이라는 메시지가 분명합니다.
- `mission-12`는 “필드 validation 다음 단계는 객체 규칙”이라는 확장 흐름이 자연스럽습니다.
- `mission-14`는 JWT 전에 비밀번호 저장/검증을 분리해서 이해하게 해줍니다.
- `mission-16`은 구현 중심 흐름 끝에 문서화도 품질이라는 점을 잘 붙여줍니다.

즉, 이번에 만든 신규 미션들은
기존 기본 트랙과 겹치지 않으면서도
학생이 팀 프로젝트 전에 실제로 많이 아쉬워하는 API 기본기를 보강하는 방향으로 잘 맞춰졌다고 판단합니다.

## 번호 이동 미션 smoke check

신규 삽입 미션만 검증하면 실제 22개 기본 트랙 전체가 온전히 동작하는지는 아직 부족할 수 있습니다.
그래서 기존 트랙에서 번호를 옮겨 온 미션도 대표 두 개를 실제로 실행해 확인했습니다.

### mission-13-todo-jpa

실행 명령:

```bash
cd missions/mission-13-todo-jpa/starter
../run-in-docker.sh test
```

결과:
- Public Tests: passed=2, failed=0

확인한 것:
- 번호를 옮긴 뒤에도 Docker Compose 실행이 정상 동작합니다.
- summary 출력도 `mission 13 todo jpa`로 정리되었습니다.
- `starter/settings.gradle`, `README`, compose 이름까지 새 번호 체계에 맞게 맞췄습니다.

### mission-15-auth-jwt

실행 명령:

```bash
cd missions/mission-15-auth-jwt/starter
../run-in-docker.sh test
```

결과:
- Public Tests: passed=2, failed=0

확인한 것:
- 디렉토리 이름을 바꿔도 public test와 Docker 실행 흐름은 그대로 유지됩니다.
- 즉, 새 번호 체계가 단순 문서상의 계획이 아니라 실제 실행 가능한 구조라는 점을 확인했습니다.
