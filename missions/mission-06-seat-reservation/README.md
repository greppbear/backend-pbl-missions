# Mission 06 - Seat Reservation Domain

## 미션 소개

이 미션에서는 공연장 좌석 예약 도메인을 구현합니다.
좌석 상태 전이(예약 가능 -> 예약됨 -> 예약 취소)를 명확히 모델링합니다.

## 학습 목표

* 도메인 중심 상태 설계
* 상태 전이 규칙 구현
* 예외 중심 비즈니스 로직 작성

## 문서 안내

* PROBLEM.md -> 문제 배경과 시나리오
* REQUIREMENTS.md -> 상태/검증/예외 규칙
* TEST_SPEC.md -> 자동 채점 기준
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

학생 로컬 실행과 자동 채점은 동일한 Docker 기반 Java 21 / Gradle 8.10.2 환경을 기준으로 합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh`를 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* 객체지향 설계
* 컬렉션
* 예외 처리
