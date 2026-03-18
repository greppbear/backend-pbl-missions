# Mission 05 Starter

할인 정책 계산기 구현 미션 시작 템플릿입니다.

## 실행 환경

- Docker
- Docker가 어렵다면 Java 17+ / Gradle 8+ 직접 설치 후 실행 가능

## 권장 실행

학생 로컬 실행과 채점 환경을 맞추기 위해 Docker 실행을 권장합니다.

`starter/` 디렉토리에서 실행:

```bash
../run-in-docker.sh
```

## 실행

```bash
gradle test
```

Docker 대신 로컬 Java/Gradle을 사용할 때만 위 명령을 사용하세요.

## 구현 위치

- `src/main/java/DiscountPolicy.java`
- `src/main/java/FixedAmountDiscountPolicy.java`
- `src/main/java/RateDiscountPolicy.java`
- `src/main/java/OrderCalculator.java`

## 공개 테스트

- `src/test/java/DiscountPolicyPublicTest.java`

초기 상태에서는 테스트가 실패하도록 구성되어 있습니다.
요구사항(`REQUIREMENTS.md`)을 기준으로 구현을 완성해 주세요.

## 제출 전 점검

- `CHECKLIST.md`를 확인해 PR 전 점검을 완료하세요.
- `../run-in-docker.sh` 실행 결과와 `gradle test` 결과가 동일한지 확인하세요.

