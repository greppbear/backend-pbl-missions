# Mission 08 - Board API

## 미션 소개

이 미션에서는 게시글 CRUD API를 구현합니다.
요청/응답 DTO를 분리하고,
작성/조회/수정/삭제 전 과정을 일관된 REST 규칙으로 제공하는 것이 핵심입니다.

## 학습 목표

* CRUD API 설계
* DTO 기반 요청/응답 분리
* 리소스 미존재/검증 실패 처리
* 응답 구조 및 상태 코드 일관성 유지

## 문서 안내

* PROBLEM.md -> 게시판 API 요구 배경
* REQUIREMENTS.md -> 기능/검증/예외 규칙
* API_SPEC.md -> 엔드포인트 명세
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`을 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Spring Web
* RESTful API 기본
* DTO/Entity 분리
