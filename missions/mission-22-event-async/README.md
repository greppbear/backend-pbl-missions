# Mission - Event Async API

## 미션 소개

이 미션에서는 주문 생성 시 Spring Event를 발행하고,
비동기 리스너로 알림과 감사 로그를 처리하는 API를 구현합니다.

핵심은 주문 처리와 부가 처리의 관심사 분리 및 비동기 실행입니다.

## 학습 목표

* Spring ApplicationEvent / @EventListener 이해
* @Async를 활용한 비동기 처리
* 이벤트 기반 아키텍처의 장점 이해
* 스레드 풀 구성과 비동기 실행 흐름

## 문서 안내

* PROBLEM.md -> 동기 처리의 문제점과 이벤트 도입 배경
* REQUIREMENTS.md -> 기능/이벤트/비동기 요구사항
* API_SPEC.md -> API 명세
* TEST_SPEC.md -> 공개/숨김 테스트 기준
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

학생 로컬 실행과 자동 채점은 동일한 Docker 기반 Java 17 / Gradle 8.10.2 환경을 기준으로 합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`을 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Spring Boot 기초
* REST API 기본
* 멀티스레드/비동기 기본 개념
