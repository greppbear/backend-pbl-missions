# Mission 14 - Inventory Transaction API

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
* TEST_SPEC.md -> 자동 채점 기준
* starter/ -> 시작용 Gradle 템플릿 및 공개 테스트 예시

## 선수 지식

* Spring Transaction
* JPA
* 도메인 예외 처리
