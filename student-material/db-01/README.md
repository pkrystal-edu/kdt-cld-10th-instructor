# DB 1 · 관계형 데이터베이스와 조회

실습 예정일: **2027년 01/07 (목)** · 12문제

DBeaver에서 **개인 실습용 MySQL 8.4**에 먼저 연결한 뒤 [setup.sql](setup.sql) 전체를 실행하세요. 이미 올바른 실습 데이터가 있다면 상태를 확인하고 이어서 풉니다. 다음 `query.sql`은 문제별로 열어 작성합니다. JDBC는 해당 문제의 `Main.java`와 DB 3 안내를 따르세요.

## 문제 목록

- [01. 접속하고 테이블 확인하기](#q-01) · 하
- [02. 가격표에서 두 공방만 골라 보기](#q-02) · 하
- [03. 이메일이 아직 없는 회원](#q-03) · 하
- [04. BASIC 회원만 골라 보기](#q-04) · 하
- [05. 예산에 맞는 공방 찾기](#q-05) · 하
- [06. 취소된 예약만 모아 보기](#q-06) · 하
- [07. 이메일이 기록된 회원 수 세기](#q-07) · 하
- [08. 예약 상태별 건수 세기](#q-08) · 하
- [09. 날짜별 유효 예약 집계](#q-09) · 중
- [10. 빈자리 현황에 표시 문구 붙이기](#q-10) · 중
- [11. 날짜별 유효 예약 보고서 만들기](#q-11) · 중
- [12. 날짜를 일일 보고서에 맞게 표시](#q-12) · 상

<a name="q-01"></a>

## 01. 접속하고 테이블 확인하기 · 하

시작 파일: [query.sql](01/query.sql)

공방 예약 실습 DB를 준비합니다. 이 차시의 `setup.sql`을 열고 DBeaver에서 개인 로컬 MySQL에 연결한 뒤 스크립트 전체를 실행하세요. SELECT VERSION(); 값이 수업 버전인 8.4.x인지 먼저 확인하세요. 현재 스키마를 확인하고 회원과 예약이 각각 몇 건인지 조회하세요. 기존 DB나 운영 DB에는 실행하지 않습니다.

### 사용할 이름과 조건

스키마 `cld10_workshop`; 회원 `members`, 예약 `bookings`. DBeaver에서 초기화 SQL부터 실행하는 설치·접속 실습입니다.

#### 예상 결과

```text
MySQL 8.4.x (패치 번호는 달라도 됩니다)
스키마: cld10_workshop
회원 4건 · 예약 6건
```

<details>
<summary>힌트 1</summary>

현재 DB 이름을 반환하는 MySQL 함수를 찾아보세요.

</details>

<details>
<summary>힌트 2</summary>

초기화한 연결에서 `SELECT` 뒤에 `DATABASE()`를 써서 현재 DB를 확인하세요. 건수를 셀 때는 `SELECT` 뒤에 `COUNT(*)`를 두고, `FROM` 뒤에 `members`와 `bookings`를 하나씩 넣어 두 번 실행해 보세요.

</details>

<a name="q-02"></a>

## 02. 가격표에서 두 공방만 골라 보기 · 하

시작 파일: [query.sql](02/query.sql)

18,000원 이하인 공방을 찾으세요. 공방 번호·이름·가격 세 열만 출력합니다. 가격이 낮은 순, 가격이 같으면 번호가 큰 순으로 정렬하고 앞의 두 건만 남기세요.

### 사용할 이름과 조건

`workshops`에서 `workshop_id`, `title`, `fee` 순으로 출력합니다. 18,000원도 포함합니다.

#### 예상 결과

```text
workshop_id | title | fee
40 | 자수 | 14000
30 | 수채화 | 18000
```

<details>
<summary>힌트 1</summary>

18,000원도 조건에 포함합니다.

</details>

<details>
<summary>힌트 2</summary>

`SELECT` 뒤에는 `workshop_id`, `title`, `fee`를 쉼표로 나열하고 `FROM` 뒤에는 `workshops`를 넣으세요. `WHERE`에서 `fee`와 `18000`을 비교하세요. `ORDER BY`의 첫 기준은 가격, 둘째 기준은 공방 번호예요. 둘째 기준에만 `DESC`를 붙이고, 마지막 `LIMIT` 뒤에 가져올 개수를 쓰세요.

</details>

<a name="q-03"></a>

## 03. 이메일이 아직 없는 회원 · 하

시작 파일: [query.sql](03/query.sql)

이메일을 남기지 않은 회원의 번호와 이름을 번호 오름차순으로 출력하세요. 빈 문자열이 아니라 NULL인 행만 골라야 합니다.

### 사용할 이름과 조건

`members`의 `email`을 확인하고 `member_id`, `display_name` 순으로 출력합니다.

#### 예상 결과

```text
member_id | display_name
2 | 유리
4 | 온유
```

<details>
<summary>힌트 1</summary>

비어 있는 값과 길이가 0인 문자열은 다릅니다.

</details>

<details>
<summary>힌트 2</summary>

`SELECT` 뒤에는 `member_id`, `display_name`, `FROM` 뒤에는 `members`를 넣으세요. `WHERE` 뒤에서 `email`에 `IS NULL`을 붙여 보세요. `ORDER BY`의 기준은 `member_id`예요.

</details>

<a name="q-04"></a>

## 04. BASIC 회원만 골라 보기 · 하

시작 파일: [query.sql](04/query.sql)

members에서 등급이 BASIC인 회원의 번호와 이름만 조회하세요. 회원 번호가 작은 순으로 표시하세요.

### 사용할 이름과 조건

`members`의 `tier`로 비교하고 `member_id`, `display_name`만 출력합니다.

#### 예상 결과

```text
1 | 하루
3 | 모아
```

<details>
<summary>힌트 1</summary>

tier가 BASIC인 행만 남긴 뒤 정렬하세요.

</details>

<details>
<summary>힌트 2</summary>

`SELECT` 뒤에는 `member_id`, `display_name`, `FROM` 뒤에는 `members`를 넣으세요. `WHERE`에서 `tier`를 작은따옴표로 감싼 `'BASIC'`과 비교하고, `ORDER BY` 뒤에는 `member_id`를 놓으세요.

</details>

<a name="q-05"></a>

## 05. 예산에 맞는 공방 찾기 · 하

시작 파일: [query.sql](05/query.sql)

workshops에서 가격이 14,000원 이상 18,000원 이하인 공방의 번호와 가격을 조회하세요. 공방 번호가 작은 순으로 표시하세요.

### 사용할 이름과 조건

`workshops`의 `fee`를 원 단위로 비교하고 `workshop_id`, `fee`를 출력합니다.

#### 예상 결과

```text
10 | 18000
30 | 18000
40 | 14000
```

<details>
<summary>힌트 1</summary>

14,000원과 18,000원도 모두 포함합니다.

</details>

<details>
<summary>힌트 2</summary>

`SELECT` 뒤에는 `workshop_id`, `fee`, `FROM` 뒤에는 `workshops`를 넣으세요. `WHERE`에서 `fee` 뒤에 `BETWEEN`을 쓰고, `AND` 앞뒤에 하한과 상한을 넣으세요. `ORDER BY`는 `workshop_id` 기준이에요.

</details>

<a name="q-06"></a>

## 06. 취소된 예약만 모아 보기 · 하

시작 파일: [query.sql](06/query.sql)

bookings에서 취소된 예약 번호와 예약 날짜를 조회하세요. 예약 날짜가 빠른 순서로, 같은 날짜끼리는 예약 번호가 작은 순서로 표시하세요.

### 사용할 이름과 조건

`bookings`의 `status` 값 `CANCELLED`를 사용합니다. 출력 열은 `booking_id`, `booked_on`입니다.

#### 예상 결과

```text
103 | 2027-01-03
106 | 2027-01-04
```

<details>
<summary>힌트 1</summary>

예약 상태가 CANCELLED인 행만 골라 보세요.

</details>

<details>
<summary>힌트 2</summary>

`SELECT` 뒤에는 `booking_id`, `booked_on`, `FROM` 뒤에는 `bookings`를 넣으세요. `WHERE`에서는 `status`를 `'CANCELLED'`와 비교해요. `ORDER BY` 뒤에는 날짜 열부터 놓고, 쉼표 뒤에 예약 번호 열을 놓으세요.

</details>

<a name="q-07"></a>

## 07. 이메일이 기록된 회원 수 세기 · 하

시작 파일: [query.sql](07/query.sql)

전체 회원 수와 이메일 값이 NULL이 아닌 회원 수를 한 줄에 나란히 표시하세요. 이메일 주소의 유효성은 검사하지 않습니다.

### 사용할 이름과 조건

`members`의 `email`을 확인합니다. 출력 열은 전체 수 `member_count`, 이메일 있는 수 `email_count`입니다.

#### 예상 결과

```text
4 | 2
```

<details>
<summary>힌트 1</summary>

전체 행을 세는 함수와 열의 NULL 값을 빼고 세는 함수를 비교하세요.

</details>

<details>
<summary>힌트 2</summary>

`FROM` 뒤에는 `members`를 넣으세요. `SELECT` 쪽에는 전체 행을 세는 `COUNT(*)`와 `email`의 NULL을 빼고 세는 `COUNT(email)`을 나란히 두세요. 각 식에 `AS`를 붙이고, 문제에 나온 결과 열 이름을 하나씩 붙여 보세요.

</details>

<a name="q-08"></a>

## 08. 예약 상태별 건수 세기 · 하

시작 파일: [query.sql](08/query.sql)

bookings에서 상태별 예약 건수를 조회하세요. 상태와 건수를 표시하고 상태 이름 오름차순으로 정렬하세요.

### 사용할 이름과 조건

`bookings`의 `status`와 집계 열 `booking_count`를 출력합니다.

#### 예상 결과

```text
BOOKED | 4
CANCELLED | 2
```

<details>
<summary>힌트 1</summary>

같은 status를 가진 행을 한 묶음으로 보세요.

</details>

<details>
<summary>힌트 2</summary>

`SELECT` 뒤에 `status`와 건수 식 `COUNT(*)`를 넣고, 건수에는 `AS`로 문제에 나온 이름을 붙이세요. `FROM`에는 `bookings`를 쓰고, `GROUP BY`와 `ORDER BY`에는 둘 다 `status`를 넣으세요.

</details>

<a name="q-09"></a>

## 09. 날짜별 유효 예약 집계 · 중

시작 파일: [query.sql](09/query.sql)

1월 2일부터 1월 4일까지 BOOKED인 예약만 날짜별로 세세요. 예약이 2건 이상인 날짜만 날짜 오름차순으로 출력하세요. 날짜와 예약 수만 보여주세요.

### 사용할 이름과 조건

`bookings`의 `booked_on`과 `status`를 사용합니다. 기간은 2027-01-02~04 양 끝 포함, 건수 열 이름은 `booking_count`입니다.

#### 예상 결과

```text
booked_on | booking_count
2027-01-02 | 2
```

<details>
<summary>힌트 1</summary>

개별 예약을 먼저 걸러야 합니다.

</details>

<details>
<summary>힌트 2</summary>

묶은 뒤의 개수 조건은 WHERE와 다른 절에 둡니다.

</details>

<a name="q-10"></a>

## 10. 빈자리 현황에 표시 문구 붙이기 · 중

시작 파일: [query.sql](10/query.sql)

공방 번호와 남은 자리 수, 안내 문구를 번호 순으로 출력하세요. 0석이면 ‘마감’, 1석이면 ‘마감 임박’, 나머지는 ‘예약 가능’을 표시합니다.

### 사용할 이름과 조건

`workshops`의 `workshop_id`, `seats_left`, 안내 문구 `availability` 순으로 출력합니다.

#### 예상 결과

```text
10 | 2 | 예약 가능
20 | 0 | 마감
30 | 3 | 예약 가능
40 | 1 | 마감 임박
```

<details>
<summary>힌트 1</summary>

값을 바꾸지 말고 조회 결과에 새 열을 만드세요.

</details>

<details>
<summary>힌트 2</summary>

조건에 따라 출력 값을 고르는 CASE를 써 보세요.

</details>

<a name="q-11"></a>

## 11. 날짜별 유효 예약 보고서 만들기 · 중

시작 파일: [query.sql](11/query.sql)

2027-01-02부터 2027-01-04까지 BOOKED 예약을 날짜별로 집계하세요. 한 건뿐인 날짜도 보여 주세요. 건수가 많은 순서로, 같은 건수면 빠른 날짜부터 표시하세요.

### 사용할 이름과 조건

`bookings`의 `booked_on`과 `status`를 사용하고, 출력 열은 `booked_on`, `booking_count`입니다.

#### 예상 결과

```text
2027-01-02 | 2
2027-01-03 | 1
2027-01-04 | 1
```

<details>
<summary>힌트 1</summary>

집계하기 전에 기간과 상태를 거르세요. 1건인 그룹을 제외하지 않습니다.

</details>

<a name="q-12"></a>

## 12. 날짜를 일일 보고서에 맞게 표시 · 상

시작 파일: [query.sql](12/query.sql)

1월 3일 예약의 번호와 날짜를 ‘01/03’ 형태로 조회하세요. 날짜 조건은 원본 날짜 열에 적용하고, 취소 여부와 무관하게 예약 번호 순으로 보여주세요.

### 사용할 이름과 조건

`bookings`에서 `booking_id`와 표시용 열 `display_date`만 출력합니다. 비교할 값은 `booked_on`의 2027-01-03입니다.

#### 예상 결과

```text
booking_id | display_date
103 | 01/03
104 | 01/03
```

<details>
<summary>힌트 1</summary>

비교하는 값과 보여주는 값을 나눠 생각해보세요.

</details>

<details>
<summary>힌트 2</summary>

DATE_FORMAT은 출력 열에서만 쓰면 됩니다.

</details>
