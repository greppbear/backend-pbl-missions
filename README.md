# Backend PBL Missions

이 저장소는 학생 학습 흐름에 맞춰 미션 번호를 다시 배치한
**22개 기본 백엔드 PBL 트랙의 통합안**입니다.

핵심 목표:
- 기존 `backend-pbl-missions`의 장점을 유지하면서
  학생이 더 자연스럽게 순서대로 문제를 풀 수 있는 새 기본 트랙을 검증합니다.
- DTO 경계, validation 단계화, 비밀번호 로그인 기초, OpenAPI 문서화처럼
  팀 프로젝트 전에 꼭 한 번은 밟고 가면 좋은 API 기본기를 중간에 자연스럽게 삽입합니다.
- Docker 기반 실행/public test 흐름이 실제로 유지되는지 확인합니다.

## 현재 상태

이 저장소는 아직 **원격 반영 전 통합 단계**입니다.

의미:
- 미션 구조와 문서는 실제 저장소처럼 구성되어 있습니다.
- 신규 삽입 미션의 starter/public test는 실제로 검증했습니다.
- 번호를 옮겨 온 기존 미션도 일부 smoke check를 마쳤습니다.
- dispatch workflow와 grading 저장소(`pbl-grading-system`) 연결 초안까지 정리했습니다.

즉, 지금은 **학생 학습 흐름 기준으로 재배치한 22개 기본 트랙을 로컬에서 검증하며 정리하는 단계**입니다.

## 시작 순서

학생/운영자 모두 아래 순서로 문서를 보는 것을 권장합니다.

1. `README.md`
   - 저장소 전체 목적과 순서를 확인합니다.
2. `DOCKER_GUIDE.md`
   - 로컬 실행 방식과 공통 Docker 환경을 확인합니다.
3. `EVALUATION_RUBRIC.md`
   - public test / hidden test 관점을 확인합니다.
4. 각 미션의 `README.md`
   - 미션 목표와 실행 방식을 먼저 읽습니다.
5. 각 미션의 `starter/README.md`
   - `../run-in-docker.sh` 기준 실행 명령을 확인합니다.
6. 각 미션의 `PROBLEM.md`, `REQUIREMENTS.md`, `TEST_SPEC.md`
   - 문제 상황, 구현 요구사항, 테스트 관점을 순서대로 읽고 구현합니다.

운영자 참고 문서:
- `MISSION_NUMBER_MAP.md`
- `VALIDATION_RESULT.md`
- `GITHUB_SETUP_GUIDE.md`

## 현재 트랙 구성

### Stage 1 — Java 기초
- `mission-01-java-string-utils`
- `mission-02-member-registry`
- `mission-03-attendance-manager`

### Stage 2 — 객체지향 설계
- `mission-04-library-rental`
- `mission-05-discount-policy`
- `mission-06-seat-reservation`

### Stage 3 — Spring API 기초와 계약 설계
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

## 기존 트랙과의 차이

이 22개 트랙은 기존 17개 트랙을 단순히 뒤에 덧붙인 것이 아닙니다.
학습 흐름을 더 자연스럽게 만들기 위해 아래 5개 미션을 중간에 삽입했습니다.

- `mission-09-dto-mapping-boundary`
- `mission-11-error-response-standardization`
- `mission-12-custom-validation-annotation`
- `mission-14-password-login-basic`
- `mission-16-openapi-documentation-basic`

기존 번호와의 관계는 `MISSION_NUMBER_MAP.md`를 참고하세요.

## 학생 관점에서 기대하는 학습 흐름

이 순서에서는 학생이 아래 흐름으로 API 기본기를 쌓게 됩니다.

1. CRUD API를 만든다.
2. DTO로 API 경계를 분리한다.
3. 기본 입력 검증을 적용한다.
4. 실패 응답도 계약으로 다룬다.
5. 객체 단위 validation으로 확장한다.
6. JPA와 인증으로 넘어간다.
7. 문서화도 구현 품질의 일부라는 점을 배운다.

이 흐름 덕분에 JWT, 트랜잭션, 캐시, 비동기 같은 더 무거운 주제로 넘어갈 때
학생이 덜 급하게 개념을 받아들이게 됩니다.

## 주요 문서

- `DOCKER_GUIDE.md`
  - Docker 기반 실행 방식 안내
- `EVALUATION_RUBRIC.md`
  - public test / hidden test 기준 정리
- `CODE_REVIEW_TEMPLATE.md`
  - 선택적 코드 리뷰용 템플릿
- `MISSION_NUMBER_MAP.md`
  - 기존 17개 트랙과 현재 22개 트랙 번호 매핑
- `VALIDATION_RESULT.md`
  - 삽입 미션과 일부 이동 미션 검증 결과
- `GITHUB_SETUP_GUIDE.md`
  - dispatch 및 grading 저장소 연결 절차 안내

## 실행 예시

대부분의 미션은 `starter/` 디렉토리에서 아래처럼 실행합니다.

```bash
../run-in-docker.sh test
```

예:

```bash
cd missions/mission-09-dto-mapping-boundary/starter
../run-in-docker.sh test
```

JPA/DB 미션은 `bootRun`도 함께 확인할 수 있습니다.
특히 아래 미션은 실제 MariaDB 컨테이너를 함께 띄우는 흐름을 사용합니다.

- `mission-13-todo-jpa`
- `mission-17-board-pagination`
- `mission-18-order-domain`
- `mission-19-inventory-transaction`
- `mission-20-course-enrollment`

```bash
cd missions/mission-13-todo-jpa/starter
../run-in-docker.sh test
../run-in-docker.sh bootRun
```

## 주의 사항

- 이 저장소는 아직 원격에 push하지 않는 통합 준비 상태입니다.
- grading 연결 문서는 작성되어 있지만, 실제 GitHub 원격에서 end-to-end 검증은 아직 하지 않았습니다.
- 현재 가장 신뢰할 수 있는 검증 결과는 `VALIDATION_RESULT.md`에 정리해 두었습니다.
