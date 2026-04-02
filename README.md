# Backend PBL Missions

이 저장소는 기본 백엔드 PBL 트랙 22개 미션과 starter 코드를 담고 있습니다.
미션은 Java 기초부터 Spring API, JPA, 인증, 캐시, 비동기까지 순서대로 이어집니다.

## 시작하기

처음 시작할 때는 아래 순서대로 보면 가장 편합니다.

1. `README.md`
   - 트랙 전체 흐름과 시작 순서를 확인합니다.
2. `GITHUB_SETUP_GUIDE.md`
   - assignment repository에서 채점이 동작하도록 GitHub 설정을 먼저 마칩니다.
3. `DOCKER_GUIDE.md`
   - 로컬 실행 방법과 공통 Docker 환경을 확인합니다.
4. 각 미션의 `README.md`
   - 미션 목표와 추천 실행 순서를 확인합니다.
5. 각 미션의 `PROBLEM.md`, `REQUIREMENTS.md`, `TEST_SPEC.md`
   - 문제 상황, 구현 요구사항, 테스트 관점을 순서대로 읽습니다.
6. 각 미션의 `starter/README.md`, `starter/CHECKLIST.md`
   - 실행 명령과 제출 전에 확인할 항목을 살펴봅니다.

## 과제는 어떻게 받나요

이 트랙은 보통 GitHub Classroom에서 assignment repository를 받은 뒤 진행합니다.

기본 흐름:

1. 강사님께서 공유하신 assignment 링크를 엽니다.
2. assignment를 수락합니다.
3. `devcos-pbl` 안에 생성된 본인의 assignment repository로 이동합니다.
4. 해당 repository에서 브랜치를 만들고 구현합니다.
5. 본인의 assignment repository의 `main` 브랜치로 PR을 열어 채점을 확인합니다.

## 트랙 구성

### Stage 1 — Java 기초
- `mission-01-java-string-utils`
- `mission-02-member-registry`
- `mission-03-attendance-manager`

### Stage 2 — 객체지향 설계
- `mission-04-library-rental`
- `mission-05-discount-policy`
- `mission-06-seat-reservation`

### Stage 3 — Spring API 기초와 요청/응답 설계
- `mission-07-todo-api`
- `mission-08-board-api`
- `mission-09-dto-mapping-boundary`
- `mission-10-member-api-basic-validation`
- `mission-11-error-response-standardization`
- `mission-12-custom-validation-annotation`

### Stage 4 — 영속성과 인증
- `mission-13-todo-jpa`
- `mission-14-password-login-basic`
- `mission-15-auth-jwt`
- `mission-16-openapi-documentation-basic`

### Stage 5 — 조회/도메인/운영 품질
- `mission-17-board-pagination`
- `mission-18-order-domain`
- `mission-19-inventory-transaction`
- `mission-20-course-enrollment`
- `mission-21-cache`
- `mission-22-event-async`

## 이 트랙에서 익히게 되는 흐름

이 순서에서는 아래 흐름으로 API 기본기를 차근차근 쌓게 됩니다.

1. CRUD API를 만든다.
2. DTO로 API 경계를 분리한다.
3. 입력 검증을 붙인다.
4. 실패 응답도 계약으로 다룬다.
5. 객체 단위 validation으로 확장한다.
6. JPA와 인증으로 넘어간다.
7. 문서화, 캐시, 비동기까지 운영 품질을 넓힌다.

## 공통 실행 방식

대부분의 미션은 `starter/` 디렉토리에서 아래처럼 시작합니다.

```bash
../run-in-docker.sh test
```

예:

```bash
cd missions/mission-09-dto-mapping-boundary/starter
../run-in-docker.sh test
```

애플리케이션을 직접 띄워 보고 싶다면 `bootRun`도 함께 확인할 수 있습니다.

```bash
../run-in-docker.sh bootRun
```

## 실제 DB를 함께 쓰는 미션

아래 미션은 MariaDB 컨테이너를 함께 띄우는 흐름을 사용합니다.

- `mission-13-todo-jpa`
- `mission-17-board-pagination`
- `mission-18-order-domain`
- `mission-19-inventory-transaction`
- `mission-20-course-enrollment`

예:

```bash
cd missions/mission-13-todo-jpa/starter
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

## 학습 팁

1. 먼저 `starter/README.md`를 읽고 실행 흐름을 익힙니다.
2. `../run-in-docker.sh test`로 public test를 먼저 확인합니다.
3. 테스트 실패 메시지와 `test-hints.json` 힌트를 함께 봅니다.
4. 필요하면 `bootRun`으로 API를 직접 호출해 봅니다.

## 함께 보면 좋은 문서

- `DOCKER_GUIDE.md`
  - 공통 Docker 실행 방법을 정리한 문서입니다.
- `GITHUB_SETUP_GUIDE.md`
  - assignment repository에서 Actions와 채점 연동을 준비하는 문서입니다.
- 각 미션의 `README.md`
  - 미션별 목표와 실행 순서를 확인할 수 있습니다.
- 각 미션의 `PROBLEM.md`, `REQUIREMENTS.md`, `TEST_SPEC.md`
  - 구현해야 할 내용과 테스트 관점을 차례대로 읽을 수 있습니다.
