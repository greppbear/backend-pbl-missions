# Mission 02 - Member Registry

## 미션 소개

이 미션에서는 메모리 기반 회원 관리 콘솔 프로그램을 구현합니다.
컬렉션을 사용해 회원 등록/조회/삭제를 처리하고, 중복 데이터와 예외를 명확히 다룹니다.

## 학습 목표

* `List`/`Map` 기반 데이터 관리
* 기본 CRUD 로직 구현
* 중복/미존재 상황 예외 처리
* 테스트 가능한 메서드 중심 설계

## 문서 안내

* PROBLEM.md -> 문제 배경과 시나리오
* REQUIREMENTS.md -> 구현 기능과 검증 규칙
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh`를 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Java 클래스/메서드
* 컬렉션(List, Map)
* 예외 처리
