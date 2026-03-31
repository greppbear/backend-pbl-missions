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

* PROBLEM.md -> 왜 JPA로 전환하는지와 문제 상황을 설명합니다.
* REQUIREMENTS.md -> 구현해야 할 규칙과 예외 처리 조건을 정리해 둔 문서입니다.
* API_SPEC.md -> 요청/응답 형식과 상태 코드 규칙을 확인하는 문서입니다.
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목을 정리한 문서입니다.
* starter/ -> 바로 실행해 볼 수 있는 시작 템플릿과 공개 테스트 예시가 들어 있습니다.

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
처음에는 `starter/` 디렉토리에서 `../run-in-docker.sh test`나 `../run-in-docker.sh bootRun`부터 실행해 보면 됩니다.
DB 접속값을 바꾸고 싶다면 `starter/.env.example`을 복사해 `.env`로 만든 뒤 조정해 주세요.

## 선수 지식

* Spring Boot REST API
* Spring Data JPA
* RDB 기본 개념
