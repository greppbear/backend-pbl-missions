# Mission 03 - Attendance Manager

## 미션 소개

이 미션에서는 파일 기반 출석 관리기를 구현합니다.
출석 데이터를 파일에 저장하고 다시 읽어오며, 파일 형식 검증과 예외 처리를 다룹니다.

## 학습 목표

* 파일 입출력(`java.nio.file`) 사용
* CSV 유사 텍스트 파싱
* 잘못된 데이터 형식 예외 처리
* I/O 기능의 테스트 가능한 분리

## 문서 안내

* PROBLEM.md -> 문제 배경과 시나리오
* REQUIREMENTS.md -> 기능/입력/예외 규칙
* TEST_SPEC.md -> 공개 테스트에서 확인하는 항목
* starter/ -> Docker 권장 실행 템플릿 및 공개 테스트 예시

## 실행 환경

이 미션은 로컬 실행과 채점 모두 Docker 기반 Java 21 / Gradle 8.10.2 환경에서 진행합니다.
기본 실행은 `starter/` 디렉토리에서 `../run-in-docker.sh`를 사용하며, 세부 사용법은 `starter/README.md`를 참고하세요.

## 선수 지식

* Java I/O
* 문자열 파싱
* 예외 처리
