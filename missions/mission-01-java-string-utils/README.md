# Mission 01 - Java String Utils

## 미션 소개

이 미션에서는 문자열을 안전하고 일관되게 처리하는 `StringUtils` 유틸리티 클래스를 구현합니다.
Spring 없이 순수 Java만 사용하며, 요구사항 기반으로 메서드 동작을 정확히 맞추는 연습을 합니다.

## 학습 목표

* 문자열 전처리(공백 정규화, 대소문자 처리) 구현
* 입력 검증과 예외 처리 습관 익히기
* 정적 유틸리티 클래스 설계(`final`, `static`, 생성자 제한)
* 명세 기반 구현과 자동 테스트 대응

## 문서 안내

* PROBLEM.md -> 문제 배경과 시나리오
* REQUIREMENTS.md -> 구현해야 할 기능 및 규칙
* TEST_SPEC.md -> 자동 채점 기준(공개/숨김 테스트 범위)
* starter/ -> 시작용 Gradle 템플릿 및 공개 테스트 예시

## 실행 환경

학생 로컬 실행과 자동 채점은 동일한 Docker 기반 Java 21 / Gradle 8.10.2 환경을 기준으로 합니다.
실행은 `Dockerfile`과 `run-in-docker.sh`를 기준으로 맞추며, 세부 사용법은 `starter/README.md`를 참고하세요.

추가 규칙:
- `mission-01` starter는 `default package` 기준입니다.
- `StringUtils.java`에 별도의 `package` 선언을 추가하지 마세요.

## 선수 지식

* Java 기초 문법
* 메서드, 클래스, 예외 처리
* 문자열(String) 기본 API
