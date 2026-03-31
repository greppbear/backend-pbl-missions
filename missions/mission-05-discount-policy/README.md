# Mission 05 - Discount Policy Calculator

## 미션 소개

이 미션에서는 주문 금액 계산 로직을 할인 정책별로 분리해 구현합니다.
전략 패턴 형태로 정책을 교체 가능하게 설계하는 것이 핵심입니다.

## 학습 목표

* 인터페이스 기반 설계
* 정책 분리와 조합
* 테스트하기 쉬운 계산 로직 구성

## 문서 안내

* PROBLEM.md -> 문제 배경과 시나리오
* REQUIREMENTS.md -> 정책별 계산 규칙
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh`를 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* 인터페이스
* 다형성
* 객체 조합
