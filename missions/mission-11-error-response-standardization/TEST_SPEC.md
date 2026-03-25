# Test Spec

## public test에서 보는 것

- validation 실패 시 공통 응답 구조를 쓰는지
- duplicate/not found도 같은 응답 계약을 쓰는지
- 상태 코드가 정확한지
- validation 실패에서 fieldErrors가 내려가는지

## hidden test에서 추가로 볼 것

- 일부 예외만 공통 처리에서 빠지지 않는지
- fieldErrors 구조가 빈 배열/잘못된 형식이 아닌지
- Controller별로 에러 포맷이 달라지지 않는지
