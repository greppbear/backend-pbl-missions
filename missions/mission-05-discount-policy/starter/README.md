# Mission 05 Starter

할인 정책 계산기 구현 미션 시작 템플릿입니다.

## 실행 환경

- Docker
- Docker가 아직 익숙하지 않다면 Java 25+ / Gradle 9.4+를 직접 설치해 실행해도 됩니다.

## 권장 실행

로컬에서 실행할 때와 채점 환경을 최대한 비슷하게 맞추려면 Docker 실행을 추천합니다.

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

## 제출 전에 한 번 더 확인해 보기

- `CHECKLIST.md`를 한 번 훑어보고 빠진 항목이 없는지 확인해 주세요.
- `../run-in-docker.sh` 실행 결과와 `gradle test` 결과가 동일한지 확인하세요.

