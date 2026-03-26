# Evaluation Rubric

이 문서는 `backend-pbl-missions`의 자동 채점 기준을 설명합니다.

현재 기준:
- public test
- hidden test
- 테스트 실행 성공 여부

## Public Test

public test는 학생에게 공개되는 테스트입니다.

역할:
- 대표 기능 시나리오를 검증합니다.
- 학생이 IDE나 Docker 환경에서 직접 실행할 수 있습니다.
- 이번 22개 기본 트랙에서는 가능한 한 학생이 **로컬에서 학습 포인트를 체감할 수 있게** 설계합니다.

예:
- DTO가 내부 필드를 노출하는지
- `@Valid`가 실제 요청 흐름에 연결됐는지
- 공통 오류 응답 계약이 맞는지

## Hidden Test

hidden test는 채점 시에만 실행되는 비공개 테스트입니다.

역할:
- edge case를 검증합니다.
- public test를 하드코딩으로 우회하는 구현을 방지합니다.
- public test보다 더 큰 입력, 더 엄격한 계약, 구조적 조건을 검증할 수 있습니다.

## 최종 판단 원칙

기본 원칙:
- public test와 hidden test를 모두 통과하면 `PASS`
- 일부 테스트가 실패하면 `FAIL`
- 테스트 리포트가 생성되지 않거나 실행 자체가 깨지면 `FAIL`

## 설계 의도

이 22개 기본 트랙은 가능한 한 public test만으로도 학생이 학습 포인트를 확인할 수 있게 설계합니다.

즉:
- public test는 단순 기능 확인만 하지 않습니다.
- 학생이 왜 고쳐야 하는지 힌트를 얻을 수 있는 대표 실패 시나리오를 담습니다.
- hidden test는 그 다음 단계의 보강 역할을 맡습니다.

## 현재 상태

- 신규 삽입 미션의 public test는 `VALIDATION_RESULT.md` 기준으로 실제 검증했습니다.
- hidden grading 저장소와의 로컬 연계 검증은 완료했고, 원격 GitHub 연계 검증은 아직 남아 있습니다.
- 따라서 이 문서는 현재 구조 기준의 채점 원칙을 설명하는 문서입니다.
