# Mission 15 - Course Enrollment Concurrency API

## 미션 소개

이 미션에서는 정원 제한이 있는 수강신청 API를 구현합니다.
여러 사용자가 동시에 신청해도 정원 초과와 중복 신청이 발생하지 않도록
동시성 제어를 적용해야 합니다.

## 학습 목표

* 경쟁 조건(Race Condition) 이해
* 정원 제한 검증과 원자적 처리
* 중복 신청 방지
* 동시성 환경에서 데이터 정합성 유지

## 문서 안내

* PROBLEM.md -> 동시성 이슈 배경/시나리오
* REQUIREMENTS.md -> 기능/정합성/예외 규칙
* API_SPEC.md -> 엔드포인트 명세
* TEST_SPEC.md -> 동시성 중심 채점 기준
* starter/ -> 시작용 Gradle 템플릿 및 공개 테스트 예시

## 선수 지식

* 트랜잭션
* 락(비관적/낙관적) 또는 원자적 업데이트
* Spring/JPA 기본
