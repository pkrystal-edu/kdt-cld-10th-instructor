# DB 2 · 조인 · 서브쿼리 · 테이블 설계

실습 예정일: **2027년 01/08 (금)** · 10문제

DBeaver에서 **개인 실습용 MySQL 8.4**에 먼저 연결한 뒤 [setup.sql](setup.sql) 전체를 실행하세요. 이미 올바른 실습 데이터가 있다면 상태를 확인하고 이어서 풉니다. 다음 `query.sql`은 문제별로 열어 작성합니다. JDBC는 해당 문제의 `Main.java`와 DB 3 안내를 따르세요.

## 문제 목록

- [01. 예약표에 회원과 공방 이름 붙이기](#q-01) · 하
- [02. 취소 예약의 회원과 공방 확인](#q-02) · 하
- [03. 예약 0건인 공방도 목록에 남기기](#q-03) · 중
- [04. 평균보다 저렴한 공방 찾기](#q-04) · 중
- [05. 현장 데스크에서 보는 유효 예약 뷰](#q-05) · 중
- [06. 유효 예약이 없는 회원 찾기](#q-06) · 중
- [07. 예약 건수와 예약한 사람 수 비교](#q-07) · 중
- [08. 없는 예약에는 출석을 남기지 않기](#q-08) · 상
- [09. 예약이 있어도 출석 값이 잘못되면?](#q-09) · 상
- [10. 조회 인덱스 후보를 실행 계획으로 읽기](#q-10) · 도전

<a name="q-01"></a>

## 01. 예약표에 회원과 공방 이름 붙이기 · 하

시작 파일: [query.sql](01/query.sql)

BOOKED인 예약마다 예약 번호·회원 이름·공방 이름을 보여주세요. 예약 번호 오름차순으로 출력합니다.

### 사용할 이름과 조건

`bookings.booking_id`, `members.display_name`, `workshops.title` 순으로 출력합니다. 예약의 `member_id`와 `workshop_id`가 연결 키입니다.

#### 예상 결과

```text
101 | 하루 | 도자기
102 | 유리 | 도자기
104 | 유리 | 수채화
105 | 모아 | 가죽 공예
```

<details>
<summary>힌트 1</summary>

예약은 회원과 공방의 번호를 가지고 있습니다.

</details>

<details>
<summary>힌트 2</summary>

`FROM`은 `bookings`에서 시작하세요. 첫 `JOIN`의 `ON`에서는 예약과 회원의 `member_id`, 둘째 `JOIN`의 `ON`에서는 예약과 공방의 `workshop_id`를 각각 이어 보세요. `SELECT`에는 예약의 `booking_id`, 회원의 `display_name`, 공방의 `title`을 순서대로 쓰고, `WHERE`는 예약의 `status`를 확인하는 자리예요.

</details>

<a name="q-02"></a>

## 02. 취소 예약의 회원과 공방 확인 · 하

시작 파일: [query.sql](02/query.sql)

취소된 예약만 골라 예약 번호, 회원 이름, 공방 이름을 표시하세요. 예약 번호가 작은 순으로 정렬하세요.

### 사용할 이름과 조건

`bookings.booking_id`, `members.display_name`, `workshops.title` 순으로 출력합니다. `bookings.status`는 `CANCELLED`입니다.

#### 예상 결과

```text
103 | 하루 | 가죽 공예
106 | 모아 | 수채화
```

<details>
<summary>힌트 1</summary>

bookings에 저장된 두 ID를 기준으로 members와 workshops를 각각 연결하세요.

</details>

<details>
<summary>힌트 2</summary>

`FROM`은 `bookings`로 시작하고, 두 `JOIN`의 `ON`에서 `member_id`와 `workshop_id`를 각각 같은 이름의 키와 연결하세요. `SELECT`에는 문제에서 지정한 세 테이블의 출력 열을 놓고, `WHERE`에는 예약의 `status`와 `'CANCELLED'`를 비교하는 조건을 넣으세요. `ORDER BY`의 기준은 예약 번호예요.

</details>

<a name="q-03"></a>

## 03. 예약 0건인 공방도 목록에 남기기 · 중

시작 파일: [query.sql](03/query.sql)

모든 공방의 번호와 BOOKED 예약 수를 공방 번호 순으로 보여주세요. 취소 예약은 제외하되 유효 예약이 없는 공방은 0건으로 남기세요.

### 사용할 이름과 조건

`workshops.workshop_id`와 집계 열 `booking_count`를 출력합니다. `bookings`의 `workshop_id`와 `status`를 확인하세요.

#### 예상 결과

```text
10 | 2
20 | 1
30 | 1
40 | 0
```

<details>
<summary>힌트 1</summary>

공방 목록을 조인의 왼쪽에 둡니다.

</details>

<details>
<summary>힌트 2</summary>

취소 제외 조건을 연결할 때 적용하고, 짝이 있는 예약 번호만 세세요.

</details>

<a name="q-04"></a>

## 04. 평균보다 저렴한 공방 찾기 · 중

시작 파일: [query.sql](04/query.sql)

전체 공방 가격 평균을 구하는 서브쿼리를 만든 뒤, 평균보다 저렴한 공방의 번호와 가격만 번호 순으로 출력하세요. 평균을 숫자로 직접 쓰지 마세요.

### 사용할 이름과 조건

`workshops`의 `workshop_id`와 `fee`를 사용합니다. 평균과 같은 가격은 제외합니다.

#### 예상 결과

```text
10 | 18000
30 | 18000
40 | 14000
```

<details>
<summary>힌트 1</summary>

서브쿼리는 전체 가격 평균 한 값을 돌려줍니다.

</details>

<details>
<summary>힌트 2</summary>

평균과 같은 값은 포함하지 않습니다.

</details>

<a name="q-05"></a>

## 05. 현장 데스크에서 보는 유효 예약 뷰 · 중

시작 파일: [query.sql](05/query.sql)

유효 예약의 번호·회원 번호·공방 번호만 보여주는 v_workshop_active_bookings 뷰를 만드세요. 뷰에서 2번 회원의 예약 번호만 작은 순으로 조회해 확인하세요.

### 사용할 이름과 조건

뷰 이름은 `v_workshop_active_bookings`, 열은 `booking_id`, `member_id`, `workshop_id`입니다. 확인 쿼리는 2번 회원의 `booking_id`만 출력합니다.

#### 예상 결과

```text
booking_id
102
104
```

<details>
<summary>힌트 1</summary>

뷰를 만든 뒤 일반 테이블처럼 읽을 수 있습니다.

</details>

<details>
<summary>힌트 2</summary>

정렬은 뷰를 조회하는 문장에서 명시하세요.

</details>

<a name="q-06"></a>

## 06. 유효 예약이 없는 회원 찾기 · 중

시작 파일: [query.sql](06/query.sql)

BOOKED 상태 예약이 한 건도 없는 회원의 번호와 이름을 조회하세요. 취소된 예약만 있는 회원도 조건에 해당합니다. 회원 번호순으로 표시하세요.

### 사용할 이름과 조건

`members.member_id`, `members.display_name`만 출력합니다. 예약 확인에 쓰는 열은 `bookings.member_id`, `bookings.status`입니다.

#### 예상 결과

```text
4 | 온유
```

<details>
<summary>힌트 1</summary>

LEFT JOIN을 쓴다면 BOOKED 제한은 ON에 넣고, 연결된 예약 번호가 없는 행을 찾으세요.

</details>

<a name="q-07"></a>

## 07. 예약 건수와 예약한 사람 수 비교 · 중

시작 파일: [query.sql](07/query.sql)

2027-01-02부터 2027-01-04까지 BOOKED 예약의 총건수와, 한 번 이상 예약한 회원 수를 한 줄에 표시하세요. 여러 번 예약한 회원도 한 명으로 셉니다.

### 사용할 이름과 조건

`bookings.booked_on`, `status`, `member_id`를 사용합니다. 출력 열은 예약 건수 `booking_count`, 예약 회원 수 `booker_count`입니다.

#### 예상 결과

```text
4 | 3
```

<details>
<summary>힌트 1</summary>

행을 세는 방식과 같은 회원 번호를 한 번만 세는 방식을 비교하세요.

</details>

<a name="q-08"></a>

## 08. 없는 예약에는 출석을 남기지 않기 · 상

시작 파일: [query.sql](08/query.sql)

practice_attendance를 만드세요. 예약 번호는 기본 키이면서 bookings를 참조하는 외래 키이며, attended는 필수 0/1 값입니다. 트랜잭션에서 101번 예약에 1을 저장해 확인하고, 존재하지 않는 999번은 따로 시도해 거절되는 이유를 기록하세요. 마지막에 ROLLBACK으로 삽입 기록을 되돌리세요.

### 사용할 이름과 조건

`practice_attendance`의 열은 `booking_id`, `attended`입니다. 테이블을 만든 다음 트랜잭션을 시작하고, 의도적으로 오류가 나는 999번 문장은 따로 실행하세요.

#### 예상 결과

```text
101 → 정상 삽입
999 → 외래 키 위반
ROLLBACK 뒤 연습 기록 0건(처음 비어 있던 경우)
```

<details>
<summary>힌트 1</summary>

테이블을 먼저 만든 뒤 트랜잭션을 시작하세요.

</details>

<details>
<summary>힌트 2</summary>

외래 키 검사와 0/1 제한은 별개입니다.

</details>

<a name="q-09"></a>

## 09. 예약이 있어도 출석 값이 잘못되면? · 상

시작 파일: [query.sql](09/query.sql)

‘없는 예약에는 출석을 남기지 않기’ 실습에서 만든 practice_attendance를 사용합니다. 102번 예약이 있고 102번 출석 행은 없는 초기 상태인지 확인하세요. 개인 실습 DB의 같은 연결에서 트랜잭션을 시작하고 102번 예약의 attended에 2를 넣어 보세요. 발생한 오류를 기록하고 롤백한 뒤 출석 행이 없는지 확인하세요. 오류 후 다음 문장은 따로 실행하세요.

### 사용할 이름과 조건

`practice_attendance(booking_id, attended)`는 앞의 ‘없는 예약에는 출석을 남기지 않기’에서 만든 테이블입니다. 없다면 그 실습의 테이블 생성 단계부터 진행하세요. 오류 뒤 같은 연결에서 롤백합니다.

#### 예상 결과

```text
출석 값 CHECK 제약 위반
롤백 후 102번 출석 행 0건
```

<details>
<summary>힌트 1</summary>

예약 번호는 유효합니다. 이번엔 attended 값의 CHECK 제약이 지켜졌는지 보세요.

</details>

<a name="q-10"></a>

## 10. 조회 인덱스 후보를 실행 계획으로 읽기 · 도전

시작 파일: [query.sql](10/query.sql)

bookings에서 날짜와 상태가 모두 같은 행을 찾는 조회를 EXPLAIN으로 확인하세요. (booked_on, status) 순서 인덱스를 하나 만든 뒤 같은 조회를 다시 확인하고 possible_keys·key·rows를 비교하세요. 데이터가 작은 경우 실제 사용 인덱스가 바뀌지 않아도 이유를 적으면 됩니다.

### 사용할 이름과 조건

`bookings`에서 `booked_on`은 2027-01-02, `status`는 `BOOKED`로 두고 `booking_id`를 조회합니다. 같은 쿼리를 전후 비교하고 직접 만든 `idx_practice_booked_status` 인덱스만 제거합니다.

#### 예상 결과

```text
인덱스 전·후 계획 2개 + 비교 1문장. 특정 key나 rows 숫자는 정답으로 고정하지 않습니다.
```

<details>
<summary>힌트 1</summary>

후보 인덱스와 실제 선택 인덱스는 다릅니다.

</details>

<details>
<summary>힌트 2</summary>

인덱스가 항상 테이블 스캔보다 유리한 것은 아닙니다.

</details>
