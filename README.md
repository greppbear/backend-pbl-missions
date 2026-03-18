# Backend PBL Missions

이 저장소는 **Java부터 Spring까지 단계적으로 학습할 수 있는 백엔드 PBL(Problem Based Learning) 미션 모음**입니다.

학생은 각 미션의 요구사항을 분석하고 직접 구현하며
실제 백엔드 개발 과정과 유사한 경험을 하게 됩니다.

---

# 학습 목표

이 미션들은 다음 역량을 기르는 것을 목표로 합니다.

* Java 기반 로직 구현 능력
* 객체지향 설계 능력
* Spring 기반 REST API 개발
* JPA 기반 데이터 처리
* Validation 및 예외 처리
* 인증 / 트랜잭션 / 동시성 문제 이해
* 요구사항 분석 → 구현 → 테스트 → 개선의 반복 경험

---

# 진행 방식

1. 각 미션 폴더의 README.md를 읽습니다.
2. 문제 설명과 요구사항을 확인합니다.
3. 기능을 직접 구현합니다.
4. GitHub에 코드를 제출합니다.
5. 자동 채점 및 피드백을 확인합니다.

Docker가 익숙하지 않다면 아래 가이드를 먼저 확인하세요.

- `DOCKER_GUIDE.md`
- `GITHUB_SETUP_GUIDE.md`

---

# Repository 구조

```
backend-pbl-missions

missions
 ├ mission-01-java-string-utils
 ├ mission-02-member-registry
 ├ mission-03-attendance-manager
 ├ mission-04-library-rental
 ├ mission-05-discount-policy
 ├ mission-06-seat-reservation
 ├ mission-07-todo-api
 ├ mission-08-board-api
 ├ mission-09-member-api
 ├ mission-10-todo-jpa
 ├ mission-11-board-pagination
 ├ mission-12-order-domain
 ├ mission-13-auth-jwt
 ├ mission-14-inventory-transaction
 ├ mission-15-course-enrollment
 ├ mission-cache
 └ mission-event-async
```

각 미션은 다음 문서로 구성됩니다.

* README.md
  → 미션 소개 및 학습 목표

* PROBLEM.md
  → 문제 상황 설명

* REQUIREMENTS.md
  → 구현해야 할 기능

* API_SPEC.md
  → API 명세 (Spring 미션)

* TEST_SPEC.md
  → 테스트 관점 설명

---

# 평가 방식

미션 평가는 다음 기준으로 진행됩니다.

| 항목     | 비율  |
| ------ | --- |
| 기능 구현  | 70% |
| 코드 품질  | 20% |
| 테스트 코드 | 10% |

자동 채점 기준은 미션마다 다를 수 있습니다.

평가 운영 문서:

* `EVALUATION_RUBRIC.md`
  → 70/20/10 점수 기준 상세 루브릭
* `TUTOR_REVIEW_TEMPLATE.md`
  → 강사/튜터 리뷰 코멘트 템플릿
* `.github/pull_request_template.md`
  → 학생 PR 자기점검 템플릿

---

# 권장 학습 순서

1️⃣ Java 기초
2️⃣ 객체지향 설계
3️⃣ Spring REST API
4️⃣ JPA 및 영속성
5️⃣ 인증 / 트랜잭션 / 동시성

전체 커리큘럼은 다음 문서를 참고하세요.

```
SPRING_BACKEND_PBL_CURRICULUM_15.md
```

---

# 주의 사항

* 요구사항을 정확히 읽고 구현하세요.
* 테스트 통과만을 목표로 하기보다 구조와 가독성을 고려하세요.
* hidden test가 존재할 수 있으므로 edge case를 충분히 고려하세요.

---

# 미션 요약

| 미션 | 핵심 주제 | 한 줄 요약 |
| --- | --- | --- |
| mission-01-java-string-utils | Java 문자열 처리 | 문자열 유틸리티 메서드를 명세대로 구현한다. |
| mission-02-member-registry | 컬렉션 CRUD | 메모리 기반 회원 등록/조회/삭제와 중복 검증을 구현한다. |
| mission-03-attendance-manager | 파일 I/O | 출석 데이터를 파일에 저장/로드하고 형식을 검증한다. |
| mission-04-library-rental | 상태 기반 도메인 | 도서 등록/대출/반납과 상태 전이를 관리한다. |
| mission-05-discount-policy | 전략 패턴 | 할인 정책을 분리해 주문 금액 계산기를 구현한다. |
| mission-06-seat-reservation | 예약 도메인 | 좌석 예약/취소와 중복 예약 방지를 구현한다. |
| mission-07-todo-api | Spring REST 입문 | TODO 생성/조회/완료 API를 계층 분리로 구현한다. |
| mission-08-board-api | CRUD API | 게시글 작성/조회/수정/삭제 API를 DTO 기반으로 구현한다. |
| mission-09-member-api | Validation/예외 처리 | 회원 API에 입력 검증과 공통 예외 응답을 적용한다. |
| mission-10-todo-jpa | JPA 영속화 | TODO API를 DB 기반으로 전환하고 영속성을 보장한다. |
| mission-11-board-pagination | 페이징/정렬 | 게시글 목록에 페이지네이션과 정렬을 적용한다. |
| mission-12-order-domain | 연관관계 도메인 | 상품/주문/주문상품 모델과 총액 계산을 구현한다. |
| mission-13-auth-jwt | 인증/인가 | JWT 로그인과 인증이 필요한 API 보호를 구현한다. |
| mission-14-inventory-transaction | 트랜잭션 | 재고 감소 주문 처리의 원자성과 롤백을 보장한다. |
| mission-15-course-enrollment | 동시성 제어 | 수강신청 정원 제한과 중복 신청 방지를 동시성 환경에서 보장한다. |
| mission-cache | 캐시 | 상품 조회에 Spring Cache를 적용해 저장소 접근을 최소화한다. |
| mission-event-async | 이벤트/비동기 | Spring Event와 @Async로 주문 알림/로그를 비동기 처리한다. |

---

# 미션별 난이도

| Stage | 미션 | 난이도 |
| --- | --- | --- |
| Stage 1 (Java 기초) | mission-01 ~ mission-03 | Beginner |
| Stage 2 (객체지향 설계) | mission-04 ~ mission-06 | Beginner ~ Intermediate |
| Stage 3 (Spring 입문) | mission-07 ~ mission-09 | Intermediate |
| Stage 4 (DB/영속성) | mission-10 ~ mission-12 | Intermediate |
| Stage 5 (인증/트랜잭션/동시성) | mission-13 ~ mission-15 | Intermediate ~ Advanced |
| 추가 미션 (캐시/이벤트) | mission-cache, mission-event-async | Intermediate ~ Advanced |
