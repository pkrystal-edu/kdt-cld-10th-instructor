# DB 1 모범 답안·해설

실습 예정일: **2027년 01/07 (목)** · 12문제

수강생 자료의 표시 번호 순입니다.

## 01. 접속하고 테이블 확인하기

답안 파일: [solution.sql](01/solution.sql)

`DATABASE()`가 다른 스키마를 가리키면 집계도 엉뚱한 테이블에서 나와요. 초기화 SQL 실행 후 스키마와 두 테이블의 총 행 수를 각각 확인하세요.

## 02. 가격표에서 두 공방만 골라 보기

답안 파일: [solution.sql](02/solution.sql)

두 정렬 기준의 방향은 따로 정해요. `fee`는 오름차순, 같은 가격의 `workshop_id`는 내림차순이에요. `LIMIT`은 정렬 뒤에 적용돼요.

## 03. 이메일이 아직 없는 회원

답안 파일: [solution.sql](03/solution.sql)

`NULL`은 값이 없다는 뜻이라 `= NULL`로 비교하면 참이 되지 않아요. 빈 문자열도 별개이므로 `IS NULL`만 써요.

## 04. BASIC 회원만 골라 보기

답안 파일: [solution.sql](04/solution.sql)

필터에 쓰는 `tier`를 결과로 출력할 필요는 없어요. 번호와 이름 두 열을 선택하고 번호로 정렬하세요.

## 05. 예산에 맞는 공방 찾기

답안 파일: [solution.sql](05/solution.sql)

`BETWEEN`은 양 끝도 포함해요. 14,000원과 18,000원 모두 결과에 남아야 해요.

## 06. 취소된 예약만 모아 보기

답안 파일: [solution.sql](06/solution.sql)

날짜로 먼저 정렬하고 같은 날짜 안에서 번호로 정렬해요. 취소 여부는 표시가 아니라 `WHERE`로 제한해요.

## 07. 이메일이 기록된 회원 수 세기

답안 파일: [solution.sql](07/solution.sql)

`COUNT(*)`는 행 전체, `COUNT(email)`은 이메일 값이 `NULL`이 아닌 행만 세요. 주소가 유효한지는 검사하지 않아요.

## 08. 예약 상태별 건수 세기

답안 파일: [solution.sql](08/solution.sql)

`GROUP BY status`로 상태마다 한 줄을 만들고, 각 그룹의 행 수를 `COUNT(*)`로 셉니다.

## 09. 날짜별 유효 예약 집계

답안 파일: [solution.sql](09/solution.sql)

`WHERE`에서 기간과 예약 상태를 먼저 걸러요. 날짜별로 묶고 난 뒤에 건수를 비교하므로 2건 이상 조건은 `HAVING`에 써요.

## 10. 빈자리 현황에 표시 문구 붙이기

답안 파일: [solution.sql](10/solution.sql)

`CASE`는 처음 맞는 가지를 사용해요. 0석과 1석을 구분하고 나머지는 `ELSE`로 처리해요.

## 11. 날짜별 유효 예약 보고서 만들기

답안 파일: [solution.sql](11/solution.sql)

1건인 날짜도 필요하므로 `HAVING`으로 걸러내지 않아요. 집계 수를 내림차순으로, 동률인 날짜를 오름차순으로 정렬해요.

## 12. 날짜를 일일 보고서에 맞게 표시

답안 파일: [solution.sql](12/solution.sql)

`DATE_FORMAT`은 출력만 바꿔요. `WHERE`에는 원본 `booked_on`을 쓰고, 취소 상태를 걸러내지 않아요.
