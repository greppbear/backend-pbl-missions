# Mission - Product Cache API

## 미션 소개

이 미션에서는 상품 CRUD API에 Spring Cache를 적용합니다.
반복 조회에서 저장소 접근을 줄이고, 수정/삭제 시 캐시 정합성을 유지합니다.

## 학습 목표

* Spring Cache 추상화 이해 (@EnableCaching, @Cacheable, @CacheEvict)
* 캐시 적중/미스 개념 이해
* 데이터 변경 시 캐시 무효화 전략
* 캐시가 성능에 미치는 영향 체감

## 문서 안내

* PROBLEM.md -> 캐시 도입 배경과 시나리오
* REQUIREMENTS.md -> 기능/캐시/예외 요구사항
* API_SPEC.md -> API 명세
* TEST_SPEC.md -> 공개/숨김 테스트 기준
* starter/ -> 시작용 Gradle 템플릿 및 공개 테스트 예시

## 선수 지식

* Spring Boot 기초
* REST API CRUD
* Spring Cache 기본 개념
