# Mission 15 Starter

JWT 인증 API 구현 미션 시작 템플릿입니다.

## 실행 환경

- Docker
- Docker가 아직 익숙하지 않다면 Java 21+ / Gradle 8+를 직접 설치해 실행해도 됩니다.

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

- `src/main/java/AuthJwtApplication.java`
- `src/main/java/AuthController.java`
- `src/main/java/MeController.java`
- `src/main/java/SecurityConfig.java`
- `src/main/java/starter/**`

## 공개 테스트

- `src/test/java/AuthJwtStarterPublicTest.java`

이번 starter는 실행 골격과 DTO/예외 응답 뼈대만 제공합니다.
핵심 비즈니스 로직은 아직 비워 두었으니 직접 채워 넣어야 합니다.

- service 계층의 주요 생성/조회/수정/상태 변경 로직
- 요구사항에 맞는 상태 코드와 예외 응답 흐름
- persistence 또는 저장소 연동 결과를 응답 DTO에 반영하는 처리

## 제출 전에 한 번 더 확인해 보기

- `CHECKLIST.md`를 한 번 훑어보고 빠진 항목이 없는지 확인해 주세요.
- `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`으로 실행 흐름을 먼저 확인하세요.

