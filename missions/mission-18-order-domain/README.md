# Mission 18 - Order Domain API

## 미션 소개

이 미션에서는 상품(Product), 주문(Order), 주문상품(OrderItem)으로 도메인을 분리하고,
주문 생성/조회 API를 구현합니다.

핵심은 연관관계를 단순히 매핑하는 것이 아니라,
주문 총액 계산과 일관된 비즈니스 규칙을 도메인 구조 안에 배치하는 것입니다.

## 학습 목표

* JPA 연관관계 매핑(1:N, N:1)
* Aggregate 중심 도메인 모델링
* 주문 총액 계산 규칙 구현
* 트랜잭션 안에서 주문 생성 처리

## 문서 안내

* PROBLEM.md -> 주문 도메인 분리 필요성
* REQUIREMENTS.md -> 기능/검증/도메인 규칙
* API_SPEC.md -> 요청/응답 명세
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`을 사용하며, 이 미션은 MariaDB 컨테이너를 함께 기동합니다. 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Spring Data JPA
* 연관관계 매핑
* 기본 트랜잭션 처리
