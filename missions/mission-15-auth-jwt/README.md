# Mission 15 - JWT Auth API

## 미션 소개

이 미션에서는 회원가입/로그인 기능과 JWT 기반 인증을 구현합니다.
인증이 필요한 API를 보호하고, 인증 실패 상황을 일관된 응답으로 처리합니다.

## 학습 목표

* 인증 흐름(가입 -> 로그인 -> 토큰 사용) 구현
* JWT 발급/검증 처리
* 인증/인가 실패 응답 설계
* 비밀번호 안전 저장(해시)

## 문서 안내

* PROBLEM.md -> 인증 도입 배경과 시나리오
* REQUIREMENTS.md -> 기능/보안/예외 요구사항
* API_SPEC.md -> 인증 API 계약
* TEST_SPEC.md -> 공개/숨김 테스트 기준
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

학생 로컬 실행과 자동 채점은 동일한 Docker 기반 Java 17 / Gradle 8.10.2 환경을 기준으로 합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`을 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Spring Security 기초
* JWT 기본 구조
* Password Encoder 사용법
