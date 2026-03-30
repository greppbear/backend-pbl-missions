# Mission 13 Starter

TODO JPA 미션 시작 템플릿입니다.
수업 표준 환경 통일을 위해 Docker Compose 기반 실행을 권장합니다.

## 실행 환경

- Docker + Docker Compose
- (컨테이너 내부) Java 21 / Gradle 8.10.2
- DB: MariaDB 11.4.5 (기본), MySQL 8.4.2 (옵션)

## 권장 실행

`starter/` 디렉토리에서 실행:

```bash
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

MySQL 옵션:

```bash
../run-in-docker.sh test-mysql
../run-in-docker.sh bootRun-mysql
```

기본 설정은 `starter/.env.example`을 사용합니다.
DB 계정/포트 등을 바꾸고 싶다면 아래처럼 `.env`를 만들어 수정하세요.

```bash
cp .env.example .env
```

참고:
- 호스트 `3306` 포트가 이미 사용 중이면 `../run-in-docker.sh`는 자동으로 다른 포트를 선택합니다.
- 직접 고정 포트를 쓰고 싶다면 `.env`에서 `DB_PORT`를 지정하세요.

## 기존 Compose/Makefile 명령

기존 명령도 계속 사용할 수 있습니다.

```bash
make up
make test
make bootrun
make down
```

기본 DB 포트(`3306`) 충돌 시:

```bash
DB_PORT=3307 make up
```

## 구현 위치

- `src/main/java/TodoJpaApplication.java`
- `src/main/java/TodoController.java`
- `src/main/java/starter/**`

이번 starter는 실행 골격과 JPA 매핑 뼈대만 제공합니다.
다음 구현은 학생이 직접 완성해야 합니다.

- `TodoService`의 생성/조회/목록/완료 로직
- `Todo` 엔티티 상태 전이와 DTO 매핑 흐름 검증
- JPA 저장/조회/완료 처리의 일관성 확인

## 공개 테스트

- `src/test/java/TodoJpaStarterPublicTest.java`

## 커버리지

```bash
../run-in-docker.sh test
```

- `build/reports/jacoco/test/html/index.html`
- `build/reports/jacoco/test/jacocoTestReport.xml`

## 종료

```bash
../run-in-docker.sh down
```

## 제출 전 점검

- `CHECKLIST.md`를 확인해 PR 전 점검을 완료하세요.
- `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`으로 실행 흐름을 먼저 확인하세요.
