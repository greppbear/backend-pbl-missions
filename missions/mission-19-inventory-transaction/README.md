# Mission 19 - Inventory Transaction API

## 미션 소개

이 미션에서는 주문 생성 시 재고를 감소시키는 API를 구현하고,
트랜잭션으로 데이터 무결성을 보장합니다.

핵심은 "일부만 반영"되는 실패를 제거하는 것입니다.

## 학습 목표

* 트랜잭션 경계 설정
* 재고 충분성 검증
* 실패 시 전체 롤백 보장
* 비즈니스 무결성(재고 음수 방지)

## 문서 안내

* PROBLEM.md -> 재고 정합성 문제 시나리오
* REQUIREMENTS.md -> 주문/재고/예외 규칙
* API_SPEC.md -> 요청/응답 명세
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`을 사용하며, 이 미션은 MariaDB 컨테이너를 함께 기동합니다. 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Spring Transaction
* JPA
* 도메인 예외 처리
