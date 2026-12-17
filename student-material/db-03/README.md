# DB 3 · 데이터 변경 · 트랜잭션 · JDBC

실습 예정일: **2027년 01/11 (월)** · 8문제

DBeaver에서 **개인 실습용 MySQL 8.4**에 먼저 연결한 뒤 [setup.sql](setup.sql) 전체를 실행하세요. 이미 올바른 실습 데이터가 있다면 상태를 확인하고 이어서 풉니다. 다음 `query.sql`은 문제별로 열어 작성합니다. JDBC는 해당 문제의 `Main.java`와 DB 3 안내를 따르세요.

## 문제 목록

- [01. 메모를 등록하고 고치고 지우기](#q-01) · 하
- [02. 예약 두 작업을 함께 되돌리기](#q-02) · 중
- [03. JDBC로 회원의 예약 조회하기](#q-03) · 중
- [04. 예약 내역을 세 표로 나누기](#q-04) · 중
- [05. 남은 좌석이 없으면 차감하지 않기](#q-05) · 중
- [06. 메모 등록이 롤백으로 사라지는지 확인](#q-06) · 중
- [07. 두 연결에서 좌석 잠금 관찰하기](#q-07) · 상
- [08. JDBC에서 예약을 원자적으로 저장하기](#q-08) · 도전

<a name="q-01"></a>

## 01. 메모를 등록하고 고치고 지우기 · 하

시작 파일: [query.sql](01/query.sql)

practice_notes에 연습 메모 901번을 ‘재료 확인’으로 등록하세요. ‘재료 확인 완료’로 고친 뒤 901번만 삭제하세요. 단계별 조회 결과를 남기고 마지막에 작업을 되돌리세요.

### 사용할 이름과 조건

`practice_notes`의 `note_id`, `message`를 사용합니다. ID는 901이고 등록·수정·삭제·확인은 같은 연결에서 진행합니다.

시작 전에 901번 메모가 없는지 조회하세요. 이미 있다면 기존 내용을 지우지 말고 개인 실습 데이터의 초기 상태를 확인하세요.

#### 예상 결과

```text
등록: 재료 확인
변경: 재료 확인 완료
삭제: 901번 0건
```

<details>
<summary>힌트 1</summary>

트랜잭션 안에서 세 작업을 연습하세요.

</details>

<details>
<summary>힌트 2</summary>

901번이 없는지 먼저 확인한 뒤 `START TRANSACTION`으로 시작하세요. `INSERT`의 `VALUES`에는 번호, 메모 순으로 넣고, `UPDATE`의 `SET`에는 바꿀 `message`를 적으세요. `UPDATE`와 `DELETE` 모두 `WHERE`에서 `note_id`를 901로 제한하세요. 각 작업 뒤 같은 번호를 조회하고, 마지막에는 `COMMIT` 대신 `ROLLBACK`을 쓰세요.

</details>

<a name="q-02"></a>

## 02. 예약 두 작업을 함께 되돌리기 · 중

시작 파일: [query.sql](02/query.sql)

10번 공방에 남은 좌석이 있을 때만 한 자리를 줄이고, 4번 회원의 901번 예약을 넣으세요. 두 변경이 보이는 것을 확인한 다음 ROLLBACK하고 같은 조회를 다시 실행하세요. UPDATE가 1행을 바꾼 경우에만 INSERT를 실행하세요.

### 사용할 이름과 조건

`workshops.workshop_id`, `seats_left`로 좌석을 변경합니다. `bookings`에 넣을 값은 `booking_id=901`, `member_id=4`, `workshop_id=10`, `booked_on=2027-01-05`입니다.

#### 예상 결과

```text
작업 중: 10번 공방 1석 · 901번 예약 1건
취소 후: 10번 공방 2석 · 901번 예약 0건
```

<details>
<summary>힌트 1</summary>

좌석과 예약 등록을 같은 연결의 한 트랜잭션에 묶습니다.

</details>

<details>
<summary>힌트 2</summary>

트랜잭션 처리 중에 DDL을 실행하지 마세요.

</details>

<a name="q-03"></a>

## 03. JDBC로 회원의 예약 조회하기 · 중

시작 파일: [Main.java](03/Main.java)

IntelliJ IDEA의 프로젝트 SDK를 Eclipse Temurin 21로 선택하고 Java 프로젝트에 MySQL Connector/J 8.4.0을 의존성으로 추가하세요. DBeaver의 드라이버와는 별개입니다. 문제 폴더의 `Main.java`를 열고, TODO에 회원 번호를 바인딩하는 SQL과 준비 구문을 작성하세요.

IntelliJ의 Run → Edit Configurations에서 Main 실행 설정을 열거나 Application 설정을 추가하세요. Program arguments에 2를 입력하고, Environment variables에 로컬 MySQL 접속용 DB_USER와 DB_PASSWORD를 설정하세요. 비밀번호를 코드나 Git에 저장하지 마세요. 실행해서 BOOKED 예약 번호를 확인한 뒤, Program arguments를 4로 바꿔 다시 실행하세요.

### 사용할 이름과 조건

`Main.java`의 `int memberId`는 첫 실행 인수입니다. `bookings`의 `booking_id`, `member_id`, `status`를 사용합니다.

#### 예상 결과

```text
회원 2: 102 다음 줄 104
회원 4: 예약 번호 출력 없이 정상 종료
```

<details>
<summary>힌트 1</summary>

PreparedStatement에 값 자리표시자 ?를 한 개 둡니다.

</details>

<details>
<summary>힌트 2</summary>

결과는 ResultSet을 순회하고 예약 번호 순으로 출력합니다.

</details>

<a name="q-04"></a>

## 04. 예약 내역을 세 표로 나누기 · 중

시작 파일: [notes.md](04/notes.md)

‘예약번호, 회원번호, 회원이름, 공방번호, 공방이름, 상태’를 한 표에 넣었을 때 무엇이 반복되는지 찾으세요. 회원 2번의 이름이 바뀌면 어느 표 한 곳만 고치는지, 각 표에서 기본 키와 외래 키가 무엇인지 적으세요.

### 사용할 이름과 조건

세 테이블 이름은 `members`, `workshops`, `bookings`입니다. 표별로 기본 키를 적고, 외래 키는 어떤 표의 어느 열을 참조하는지까지 적으세요.

#### 예상 결과

```text
회원 이름은 members 한 행에서 변경. bookings.member_id와 bookings.workshop_id가 두 표를 참조.
```

<details>
<summary>힌트 1</summary>

회원이 여러 번 예약하는 경우를 생각해 보세요.

</details>

<details>
<summary>힌트 2</summary>

공방 이름 역시 예약마다 반복될 필요가 없습니다.

</details>

<a name="q-05"></a>

## 05. 남은 좌석이 없으면 차감하지 않기 · 중

시작 파일: [query.sql](05/query.sql)

개인 실습 DB에서 20번 공방의 남은 좌석이 0인지 확인하고 같은 연결에서 트랜잭션을 시작하세요. 좌석이 남아 있을 때만 1석 차감하는 UPDATE를 실행하세요. 바뀐 행 수와 남은 좌석을 확인한 뒤 롤백하세요. 새 예약은 넣지 않습니다.

### 사용할 이름과 조건

`workshops`의 `workshop_id=20`, `seats_left`를 사용합니다. `ROW_COUNT()`는 UPDATE 직후, 남은 좌석은 그 다음에 확인합니다.

#### 예상 결과

```text
변경 0행 | 남은 좌석 0
```

<details>
<summary>힌트 1</summary>

좌석이 0보다 큰지 확인하는 조건을 UPDATE의 WHERE에 포함하세요. ROW_COUNT()는 UPDATE 직후에 실행합니다.

</details>

<a name="q-06"></a>

## 06. 메모 등록이 롤백으로 사라지는지 확인 · 중

시작 파일: [query.sql](06/query.sql)

개인 실습 DB의 같은 연결에서 practice_notes의 902번 메모가 없는지 확인하세요. 트랜잭션을 시작해 902번 메모를 등록하고 행 수를 다시 확인하세요. 중간에 삭제하지 말고 ROLLBACK을 한 다음 행 수를 한 번 더 확인하세요.

### 사용할 이름과 조건

`practice_notes`의 `note_id=902`, `message='롤백 연습'`을 사용합니다. 행 수가 변하는 세 시점을 같은 연결에서 확인합니다.

#### 예상 결과

```text
시작 전 0 → 등록 후 1 → 롤백 후 0
```

<details>
<summary>힌트 1</summary>

시작 전·등록 후·롤백 후에 같은 번호로 조회하세요. 중간에 COMMIT이나 테이블 정의 변경은 하지 않습니다.

</details>

<a name="q-07"></a>

## 07. 두 연결에서 좌석 잠금 관찰하기 · 상

시작 파일: [query.sql](07/query.sql)

DBeaver에서 독립된 물리 연결 A/B를 열고, 서로 다른 CONNECTION_ID()인지 확인하세요. A에서 트랜잭션을 열어 10번 공방 행에 FOR UPDATE 잠금을 잡으세요. B에서는 잠금 대기 상한을 3초로 설정한 뒤 같은 행의 FOR UPDATE를 실행하세요. B의 대기 결과를 기록하고 양쪽 모두 ROLLBACK하세요. 작업 후 B의 연결은 닫으세요.

### 사용할 이름과 조건

`workshops`의 `workshop_id=10` 행과 `seats_left` 열을 사용합니다. 탭 두 개가 아니라 물리 연결 ID가 서로 다른지 확인합니다.

#### 예상 결과

```text
A가 보유 중: B는 잠금을 기다리다 실패
A가 해제한 뒤 재시도: B가 같은 행을 조회
```

<details>
<summary>힌트 1</summary>

서로 다른 탭이 반드시 다른 연결인 것은 아닙니다.

</details>

<details>
<summary>힌트 2</summary>

A를 끝내고 B에서 새 트랜잭션으로 다시 확인하세요.

</details>

<a name="q-08"></a>

## 08. JDBC에서 예약을 원자적으로 저장하기 · 도전

시작 파일: [Main.java](08/Main.java)

JDBC로 좌석 차감과 예약 INSERT를 한 연결에서 묶으세요. ① 남은 좌석이 0인 20번에서는 예약이 추가되지 않아야 합니다. ② 10번에서 이미 존재하는 101번 예약 번호를 넣어 실패시키면 좌석이 원래대로 돌아와야 합니다. ③ 개인 연습 DB에서만 새 번호로 성공을 확인하고, 다시 연습할 때는 성공 테스트에서 만든 예약과 좌석 변경을 함께 복구하세요.

### 사용할 이름과 조건

`Main.java`의 `bookingId`, `memberId`, `workshopId`는 이 순서로 전달됩니다. 예약일은 2027-01-05입니다. `workshops.seats_left` 변경과 `bookings` 삽입은 같은 연결에서 처리하세요.

### IntelliJ에서 실행하기

Temurin 21 프로젝트에 MySQL Connector/J 8.4.0을 추가하세요. Main.java의 주소는 개인 실습용 MySQL로 설정하고, 실행 설정의 환경 변수 DB_USER, DB_PASSWORD에 로컬 계정 정보를 입력하세요. 비밀번호를 소스 코드나 제출물에 넣지 않습니다.

프로그램 인자는 901 4 20(좌석 없음), 101 4 10(중복으로 롤백), 901 4 10(성공) 순서로 확인하세요. 성공 테스트는 901번 예약이 없는 상태에서만 하고 테스트 후 문제의 복구 조건을 따르세요.

#### 예상 결과

```text
① 예약 없음 ② 예외 전후 10번 공방 2석 ③ 새 예약 1건과 1석 감소가 함께 기록
```

<details>
<summary>힌트 1</summary>

setAutoCommit(false)로 시작하고 UPDATE가 1행일 때만 진행하세요.

</details>

<details>
<summary>힌트 2</summary>

두 작업이 모두 성공할 때만 commit, 실패 경로에는 rollback이 필요합니다.

</details>
