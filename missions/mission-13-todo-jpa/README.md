# Mission 13 - TODO API with JPA

## 미션 소개

이 미션에서는 Mission 07에서 구현한 TODO API를 메모리 저장 방식에서
JPA 기반 데이터베이스 영속화 방식으로 확장합니다.

핵심은 API 동작을 바꾸지 않고 저장소만 바꿔도 동일한 기능 품질을 유지하는 것입니다.

## 학습 목표

* JPA Entity와 Repository 기반 CRUD 구현
* API 계층과 영속성 계층의 역할 분리
* DB 저장/조회/수정의 일관성 검증
* 기존 API 계약(요청/응답/상태 코드) 유지

## 문서 안내

* PROBLEM.md -> 영속화 전환 배경과 시나리오
* REQUIREMENTS.md -> 구현 규칙/검증/예외 처리
* API_SPEC.md -> API 계약 명세
* TEST_SPEC.md -> 자동 채점 기준
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

학생 로컬 실행과 자동 채점은 동일한 Docker 기반 Java 17 / Gradle 8.10.2 환경을 기준으로 합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh test` 또는 `../run-in-docker.sh bootRun`을 사용하고, DB 설정이 필요하면 `starter/.env.example` 또는 `.env`를 조정하세요.

## 선수 지식

* Spring Boot REST API
* Spring Data JPA
* RDB 기본 개념
