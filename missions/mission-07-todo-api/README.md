# Mission 07 - TODO REST API

## 미션 소개

이 미션에서는 Spring Boot로 TODO 관리 REST API를 구현합니다.
Controller, Service, Repository 계층을 분리하고,
요청 검증과 상태 코드 처리까지 포함한 기본 API 품질을 갖추는 것이 목표입니다.

## 학습 목표

* Spring REST API 기본 구조 이해
* 계층형 아키텍처(Controller/Service/Repository) 분리
* 입력 검증과 예외 응답 처리
* API 계약(요청/응답/상태 코드) 일관성 유지

## 문서 안내

* PROBLEM.md -> 문제 배경과 사용 시나리오
* REQUIREMENTS.md -> 기능/검증/예외 처리 규칙
* API_SPEC.md -> 엔드포인트 계약 명세
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`을 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Java 기초
* Spring Boot 기초
* HTTP 메서드/상태 코드 기본
