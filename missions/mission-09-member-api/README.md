# Mission 09 - Member API with Validation

## 미션 소개

이 미션에서는 회원가입/조회 API에 입력 검증과 공통 예외 처리를 적용합니다.
API 실패 응답을 일관된 형식으로 제공해 클라이언트 연동 안정성을 높이는 것이 목표입니다.

## 학습 목표

* Bean Validation 적용(`@Valid`)
* `@ControllerAdvice` 기반 공통 예외 처리
* 실패 응답 포맷(`code`, `message`, `timestamp`) 표준화
* 비즈니스 예외(중복/미존재) 구분 처리

## 문서 안내

* PROBLEM.md -> 검증/예외 처리 필요 배경
* REQUIREMENTS.md -> 검증 항목/에러 규칙
* API_SPEC.md -> 회원 API 명세
* TEST_SPEC.md -> 자동 채점 기준
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

학생 로컬 실행과 자동 채점은 동일한 Docker 기반 Java 17 / Gradle 8.10.2 환경을 기준으로 합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh test`와 `../run-in-docker.sh bootRun`을 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Spring REST API
* Validation 어노테이션
* 예외 처리 기본
