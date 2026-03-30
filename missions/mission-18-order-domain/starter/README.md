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

## 로컬 Java/Gradle 직접 실행

Docker 대신 로컬 Java/Gradle을 사용할 때는 MariaDB를 먼저 띄우고, datasource 환경변수를 맞춘 뒤 실행하세요.
실행 환경을 가장 덜 헷갈리게 맞추려면 Docker Compose 방식을 권장합니다.

## 구현 위치

- `src/main/java`
- `src/main/java/starter/**`

## 공개 테스트

- `src/test/java/*.java`

이번 starter는 실행 골격과 DTO/예외 응답 뼈대만 제공합니다.
핵심 비즈니스 로직은 학생이 직접 완성해야 합니다.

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

## 제출 전 점검

- `CHECKLIST.md`를 확인해 PR 전 점검을 완료하세요.
- `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`으로 실행 흐름을 먼저 확인하세요.
