# Mission 13 Starter

TODO JPA 미션을 시작하는 템플릿입니다.
이번 미션은 Mission 07에서 만든 TODO API를 실제 데이터베이스에 연결해 보는 단계입니다.
처음에는 Docker Compose 기준으로 맞춰 두고 시작하는 편이 가장 수월합니다.

## 실행 환경

- Docker + Docker Compose
- (컨테이너 내부) Java 21 / Gradle 8.10.2
- DB: MariaDB 11.4.5 (기본), MySQL 8.4.2 (옵션)

## 먼저 실행해 보기

`starter/` 디렉토리에서 아래 순서로 시작하면 됩니다.

```bash
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

MySQL로도 확인해 보고 싶다면:

```bash
../run-in-docker.sh test-mysql
../run-in-docker.sh bootRun-mysql
```

Docker가 아직 익숙하지 않아도 괜찮습니다. 이 미션은 Docker Compose를 기본 흐름으로 잡아 두면 로컬에서 실행할 때와 채점할 때의 환경을 가장 비슷하게 맞출 수 있습니다.

## `.env.example` 사용 방법

기본 설정은 `starter/.env.example`에 들어 있습니다.
실제로 실행해 볼 때는 예제 파일을 바로 고치기보다, 아래처럼 `.env`를 만들어 사용하는 쪽을 추천합니다.

```bash
cp .env.example .env
```

알아두면 좋은 점:
- `.env.example`은 시작용 템플릿입니다.
- `.env`는 내 로컬 실행값을 적어 두는 용도입니다.
- 기본 설정에서는 앱 컨테이너가 `db:3306`으로 접속합니다.
- 호스트에서 직접 DB를 붙어 볼 때는 포트 매핑된 `localhost:${DB_PORT}`를 사용하면 됩니다.
- 호스트 `3306` 포트가 이미 사용 중이면 `../run-in-docker.sh`가 자동으로 다른 포트를 선택합니다.
- 직접 고정 포트를 쓰고 싶다면 `.env`에서 `DB_PORT`를 지정하면 됩니다.

## 기존 Compose/Makefile 명령

기존 Compose/Makefile 명령도 그대로 사용할 수 있습니다.

```bash
make up
make test
make bootrun
make down
```

기본 DB 포트(`3306`)가 이미 사용 중이면:

```bash
DB_PORT=3307 make up
```

## 이번 starter에서 직접 채워야 하는 부분

이번 starter는 실행 골격과 JPA 매핑 뼈대만 제공합니다.
핵심 비즈니스 로직은 아직 비워 두었으니, 아래 부분은 직접 채워 넣어야 합니다.

- `TodoService`의 생성/조회/목록/완료 로직
- `Todo` 엔티티 상태 전이와 DTO 매핑 흐름
- JPA 기준으로 저장/조회/완료 처리가 일관되게 동작하는지 확인

주로 손보게 될 위치:
- `src/main/java/TodoJpaApplication.java`
- `src/main/java/TodoController.java`
- `src/main/java/starter/**`

## 공개 테스트

- `src/test/java/TodoJpaStarterPublicTest.java`

## 커버리지

```bash
../run-in-docker.sh test
```

결과는 아래 경로에서 확인할 수 있습니다.
- `build/reports/jacoco/test/html/index.html`
- `build/reports/jacoco/test/jacocoTestReport.xml`

## 종료

```bash
../run-in-docker.sh down
```

## 제출 전에 한 번 더 확인해 보기

- `CHECKLIST.md`를 한 번 훑어보고 빠진 항목이 없는지 확인해 주세요.
- `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`으로 기본 흐름을 먼저 확인해 두면 훨씬 수월합니다.
