# Mission Starter - Event Async

이벤트 비동기 API 구현 미션 시작 템플릿입니다.

## 실행 환경

- Docker
- Docker가 아직 익숙하지 않다면 Java 25+ / Gradle 9.4+를 직접 설치해 실행해도 됩니다.

## 권장 실행

로컬에서 실행할 때와 채점 환경을 최대한 비슷하게 맞추려면 Docker 실행을 추천합니다.

`starter/` 디렉토리에서 실행:

```bash
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

## 실행

```bash
gradle test
gradle bootRun
```

Docker 대신 로컬 Java/Gradle을 사용할 때만 위 명령을 사용하세요.

## 구현 위치

- `src/main/java/starter/EventAsyncApplication.java`
- `src/main/java/starter/OrderController.java`
- `src/main/java/starter/NotificationController.java`
- `src/main/java/starter/AuditLogController.java`
- `src/main/java/starter/**`

## 공개 테스트

- `src/test/java/starter/EventAsyncStarterPublicTest.java`

초기 상태에서는 일부 테스트가 실패하도록 구성되어 있습니다.
요구사항(`REQUIREMENTS.md`)과 API 스펙(`API_SPEC.md`)을 기준으로 빠진 부분을 채워 주세요.

## 제출 전에 한 번 더 확인해 보기

- `CHECKLIST.md`를 한 번 훑어보고 빠진 항목이 없는지 확인해 주세요.
- `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`으로 실행 흐름을 먼저 확인하세요.
