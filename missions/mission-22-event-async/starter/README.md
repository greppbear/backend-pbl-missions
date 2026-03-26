# Mission Starter - Event Async

이벤트 비동기 API 구현 미션 시작 템플릿입니다.

## 실행 환경

- Docker
- Docker가 어렵다면 Java 17+ / Gradle 8+ 직접 설치 후 실행 가능

## 권장 실행

학생 로컬 실행과 채점 환경을 맞추기 위해 Docker 실행을 권장합니다.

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
요구사항(`REQUIREMENTS.md`)과 API 스펙(`API_SPEC.md`)을 기준으로 구현을 보강해 주세요.

## 제출 전 점검

- `CHECKLIST.md`를 확인해 PR 전 점검을 완료하세요.
- `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`으로 실행 흐름을 먼저 확인하세요.
