# Mission 10 Starter

TODO JPA 미션 시작 템플릿입니다.
수업 표준 환경 통일을 위해 Docker Compose 기반 실행을 권장합니다.

## 실행 환경

- Docker + Docker Compose
- (컨테이너 내부) Java 17 / Gradle 8.10.2
- DB: MariaDB 11.4.5 (기본), MySQL 8.4.2 (옵션)

## 준비

```bash
cp .env.example .env
```

## 실행 (MariaDB 기본)

```bash
make up
make test
make bootrun
```

기본 DB 포트(`3306`) 충돌 시:

```bash
DB_PORT=3307 make up
```

## 실행 (MySQL 옵션)

```bash
make up-mysql
make test-mysql
```

## 구현 위치

- `src/main/java/TodoJpaApplication.java`
- `src/main/java/TodoController.java`
- `src/main/java/starter/**`

## 공개 테스트

- `src/test/java/TodoJpaStarterPublicTest.java`

## 커버리지

```bash
make test
```

- `build/reports/jacoco/test/html/index.html`
- `build/reports/jacoco/test/jacocoTestReport.xml`

## 종료

```bash
make down
```

## 제출 전 점검

- `CHECKLIST.md`를 확인해 PR 전 점검을 완료하세요.

