# Mission 18 Starter

주문 도메인 API 구현 미션 시작 템플릿입니다.
이 미션은 실제 RDB 흐름에 익숙해지도록 Docker Compose 기반 MariaDB 실행을 기본으로 사용합니다.

## 실행 환경

- Docker + Docker Compose
- (컨테이너 내부) Java 21 / Gradle 8.10.2
- DB: MariaDB 11.4.5

## 권장 실행

`starter/` 디렉토리에서 실행:

```bash
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

기본 설정은 `starter/.env.example`에 들어 있습니다.
실제로 실행해 볼 때는 예제 파일을 바로 고치기보다, 아래처럼 `.env`를 만들어 사용하는 쪽을 추천합니다.

```bash
cp .env.example .env
```

정리하면:
- `.env.example`은 시작용 템플릿입니다.
- `.env`는 내 로컬 실행값을 적어 두는 용도입니다.
- 기본 설정에서는 앱 컨테이너가 `db:3306`으로 접속합니다.
- 호스트에서 직접 DB를 붙어 볼 때는 포트 매핑된 `localhost:${DB_PORT}`를 사용하면 됩니다.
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

## 로컬 Java/Gradle 직접 실행

Docker 대신 로컬 Java/Gradle을 사용할 때는 MariaDB를 먼저 띄우고, datasource 환경변수를 맞춘 뒤 실행하세요.
처음에는 Docker Compose 기준으로 맞춰 두고 시작하는 편이 가장 수월합니다.

## 구현 위치

- `src/main/java`
- `src/main/java/starter/**`

## 공개 테스트

- `src/test/java/*.java`

이번 starter는 실행 골격과 DTO/예외 응답 뼈대만 제공합니다.
핵심 비즈니스 로직은 아직 비워 두었으니 직접 채워 넣어야 합니다.

- service 계층의 상품 생성/주문 생성/주문 조회 로직
- 요구사항에 맞는 상태 코드와 예외 응답 흐름
- 상품/주문 조회 결과를 응답 DTO에 반영하는 처리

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

## 제출 전에 한 번 더 확인해 보기

- `CHECKLIST.md`를 한 번 훑어보고 빠진 항목이 없는지 확인해 주세요.
- `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`으로 실행 흐름을 먼저 확인하세요.
