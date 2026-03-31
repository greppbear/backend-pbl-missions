# Mission 04 - Library Rental Domain

## 미션 소개

이 미션에서는 도서 대출 도메인을 객체지향적으로 모델링합니다.
도서 상태를 기준으로 등록/대출/반납 규칙을 구현합니다.

## 학습 목표

* 도메인 객체 책임 분리
* 상태 기반 비즈니스 규칙 구현
* 잘못된 상태 전이에 대한 예외 처리

## 문서 안내

* PROBLEM.md -> 문제 배경과 시나리오
* REQUIREMENTS.md -> 기능 및 상태 전이 규칙
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh`를 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* 클래스 설계
* 캡슐화
* 컬렉션
