# Docker Guide

이 문서는 `backend-pbl-missions`를 Docker 기반으로 실행하는 방법을 정리합니다.

핵심 원칙:
- 학생 로컬 실행과 채점 환경을 최대한 비슷하게 맞춥니다.
- 대부분의 미션은 `starter/` 디렉토리에서 `../run-in-docker.sh`로 시작합니다.
- Java 버전은 `21`, Gradle 버전은 `8.10.2`를 기준으로 통일합니다.

## 공통 실행 환경

- Docker
- Docker Compose (`docker compose`)
- 컨테이너 내부 기준:
  - Java 21
  - Gradle 8.10.2

## 기본 실행 방식

대부분의 미션은 `starter/` 디렉토리에서 아래처럼 실행합니다.

```bash
../run-in-docker.sh test
```

필요하면 애플리케이션 실행도 확인합니다.

```bash
../run-in-docker.sh bootRun
```

## 예시 1 — DTO Mapping Boundary

```bash
cd missions/mission-09-dto-mapping-boundary/starter
../run-in-docker.sh test
```

## 예시 2 — Password Login Basic

```bash
cd missions/mission-14-password-login-basic/starter
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

## 예시 3 — 실제 DB를 함께 띄우는 미션

아래 5개 미션은 MariaDB 컨테이너와 앱 컨테이너를 함께 띄웁니다.

- `mission-13-todo-jpa`
- `mission-17-board-pagination`
- `mission-18-order-domain`
- `mission-19-inventory-transaction`
- `mission-20-course-enrollment`

예시는 `mission-13-todo-jpa` 기준입니다.

```bash
cd missions/mission-13-todo-jpa/starter
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

특징:
- MariaDB 컨테이너와 앱 컨테이너가 같이 올라갑니다.
- `3306`이 이미 사용 중이면 스크립트가 자동으로 다른 포트를 선택합니다.
- `.env` 또는 `.env.example`로 DB 설정을 조정할 수 있습니다.
- compose project 이름도 작업 경로 기준으로 자동 분리해서, 여러 미션을 동시에 검증할 때 충돌을 줄입니다.

## 자주 막히는 문제

### Docker daemon 연결 실패

예: `docker daemon is not running`

확인할 것:
- Docker Desktop 또는 Docker Engine 실행 상태
- `docker --version`
- `docker compose version`

### 포트 충돌

예: `3306` 이미 사용 중

대응:
- `run-in-docker.sh`가 자동으로 다른 포트를 선택하는지 확인
- 필요하면 미션의 `.env`에서 `DB_PORT`를 직접 지정

### 컨테이너 이름/미션 번호 혼란

현재 기본 트랙은 미션 번호를 다시 배치했기 때문에,
JPA/인증 미션은 기존 17개 체계와 다른 디렉토리 번호를 사용합니다.

예:
- 기존 `mission-10-todo-jpa` -> 현재 `mission-13-todo-jpa`
- 기존 `mission-13-auth-jwt` -> 현재 `mission-15-auth-jwt`

번호 매핑은 `MISSION_NUMBER_MAP.md`를 참고하세요.

## 권장 실습 습관

1. 먼저 `starter/README.md`를 읽습니다.
2. `../run-in-docker.sh test`로 public test를 먼저 확인합니다.
3. 테스트 실패 메시지와 `test-hints.json` 힌트를 함께 봅니다.
4. 그 다음 `bootRun`으로 API를 직접 확인합니다.
