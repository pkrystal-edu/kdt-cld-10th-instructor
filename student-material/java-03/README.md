# Java 3 · 클래스와 객체

실습 예정일: **2027년 01/04 (월)** · 15문제

각 문제는 독립된 연습입니다. 같은 이름의 `Main.java`가 여러 개이므로 IntelliJ에서 **해당 문제 폴더만** 별도로 열고 JDK 21로 실행하세요. 표준 입력이 있는 문제는 실행 콘솔에 예시 값을 입력하세요. 출력에 안내 문구를 추가하지 않습니다.

## 문제 목록

- [01. 연락처에 이름과 전화번호 저장하기](#q-01) · 하
- [02. 즐겨찾기에서 연락처 이름 바꾸기](#q-02) · 하
- [03. 사진이 없는 채팅방에 기본 이미지 표시하기](#q-03) · 하
- [04. 알람 이름과 시각 설정하기](#q-04) · 중
- [05. 이어폰 음량 조절하기](#q-05) · 중
- [06. 휴대폰 소리 모드 표시하기](#q-06) · 중
- [07. 책갈피에 마지막으로 읽은 쪽 저장하기](#q-07) · 중
- [08. 찍은 순서대로 사진에 번호 매기기](#q-08) · 중
- [09. 다른 패키지에서 날씨 문구 불러오기](#q-09) · 중
- [10. 가족이 함께 쓰는 장보기 메모 복사하기](#q-10) · 중
- [11. 집중 타이머 설정하기](#q-11) · 중
- [12. 사용한 쿠폰 한 장만 취소하기](#q-12) · 중
- [13. 이름이 같은 두 알람 중 하나만 켜기](#q-13) · 중
- [14. 도서관 대기표 번호 발급하기](#q-14) · 상
- [15. 미룬 알람의 이전 알림 무시하기](#q-15) · 도전

<a name="q-01"></a>

## 01. 연락처에 이름과 전화번호 저장하기 · 하

시작 파일: [Main.java](01/Main.java)

### 시작 코드와 입력

`Contact mom`과 `Contact`의 `String name`, `String phone`은 이미 있습니다. `mom.phone`을 채우면 됩니다.

### 실습 문제

시작 코드의 Contact 클래스에는 이름과 전화번호 필드가 이미 선언되어 있습니다. 연락처 하나에 ‘엄마’와 ‘010-0000-0000’을 저장한 다음, 이름과 번호를 한 줄로 출력하세요.

#### 예상 결과

```text
엄마 010-0000-0000
```

<details>
<summary>힌트 1</summary>

전화번호에는 맨 앞의 0과 하이픈이 들어갑니다.

</details>

<details>
<summary>힌트 2</summary>

new Contact()로 만든 객체의 필드에 값을 넣습니다.

</details>

<a name="q-02"></a>

## 02. 즐겨찾기에서 연락처 이름 바꾸기 · 하

시작 파일: [Main.java](02/Main.java)

### 시작 코드와 입력

원본은 `contact`, 즐겨찾기는 `favorite`입니다.

### 실습 문제

이름이 ‘지민’인 연락처 객체를 하나 만들고, 즐겨찾기 변수도 같은 객체를 가리키게 하세요. 즐겨찾기 변수를 통해 이름을 ‘지민 언니’로 바꾼 뒤 원래 연락처 변수에서 이름을 읽어 출력하세요.

#### 예상 결과

```text
지민 언니
```

<details>
<summary>힌트 1</summary>

연락처를 두 개 만들면 한쪽에서 이름을 바꿔도 다른 쪽에는 반영되지 않습니다.

</details>

<details>
<summary>힌트 2</summary>

즐겨찾기 변수에는 new 대신 기존 변수를 대입하세요.

</details>

<a name="q-03"></a>

## 03. 사진이 없는 채팅방에 기본 이미지 표시하기 · 하

시작 파일: [Main.java](03/Main.java)

### 시작 코드와 입력

`Photo`의 파일명을 받아 반환하는 `photoName`을 완성하세요.

### 실습 문제

photoName 메서드는 Photo 객체를 받으면 사진 파일명을, null을 받으면 ‘기본 이미지’를 반환합니다. ‘바다.jpg’를 저장한 사진과 null을 차례로 전달해 두 결과를 출력하세요.

#### 예상 결과

```text
바다.jpg
기본 이미지
```

<details>
<summary>힌트 1</summary>

null에서는 파일명 필드를 읽을 수 없습니다.

</details>

<details>
<summary>힌트 2</summary>

객체가 있는지 먼저 확인한 다음 파일명을 읽으세요.

</details>

<a name="q-04"></a>

## 04. 알람 이름과 시각 설정하기 · 중

시작 파일: [Main.java](04/Main.java)

### 시작 코드와 입력

`Alarm alarm`은 예시에서 만드는 객체입니다. `label()`은 문자열을 반환합니다.

### 실습 문제

new Alarm("출근", "07:30")으로 알람을 만드세요. 생성자는 전달받은 이름과 시각을 저장하고, label()은 시각과 이름을 ‘07:30 출근’처럼 반환해야 합니다. 시각은 문자열 그대로 사용하세요.

#### 예상 결과

```text
07:30 출근
```

<details>
<summary>힌트 1</summary>

label()은 생성자가 실행을 마친 뒤에 호출됩니다. 그때까지 이름과 시각을 어디에 저장해 둘까요?

</details>

<details>
<summary>힌트 2</summary>

매개변수와 필드 이름이 같으면 this로 필드를 가리킬 수 있습니다.

</details>

<a name="q-05"></a>

## 05. 이어폰 음량 조절하기 · 중

시작 파일: [Main.java](05/Main.java)

### 시작 코드와 입력

`Volume volume` 예시 코드를 유지하고 `get()`과 `set(int next)`를 구현하세요.

### 실습 문제

이어폰을 켰을 때 음량은 5입니다. Main과 같은 파일에 Volume 클래스를 작성하세요. 현재 음량은 private 필드에 보관하고, get()으로 읽습니다. set(int next)는 0~10일 때만 저장합니다. 범위를 벗어나면 직전 음량을 유지하세요. 시작 음량과 매번 설정한 뒤의 음량을 차례로 출력하세요.

#### 예상 결과

```text
5
8
8
0
0
10
```

<details>
<summary>힌트 1</summary>

범위 밖의 값이 들어오면 필드를 바꾸지 않습니다.

</details>

<details>
<summary>힌트 2</summary>

음소거인 0과 최댓값 10은 모두 허용합니다.

</details>

<a name="q-06"></a>

## 06. 휴대폰 소리 모드 표시하기 · 중

시작 파일: [Main.java](06/Main.java)

### 시작 코드와 입력

`Mode`와 `caption(Mode mode)`를 사용합니다.

### 실습 문제

휴대폰 소리 모드를 enum Mode로 정의하세요. caption(Mode)는 RING이면 ‘벨소리’, VIBRATE면 ‘진동’, SILENT면 ‘무음’을 반환합니다. 상수는 RING, VIBRATE, SILENT 순으로 선언하고 각각의 문구를 한 줄씩 출력하세요.

#### 예상 결과

```text
벨소리
진동
무음
```

<details>
<summary>힌트 1</summary>

모드는 세 가지 중 하나입니다. 입력 문자열을 비교할 필요가 없습니다.

</details>

<details>
<summary>힌트 2</summary>

switch의 각 case에서 모드 하나에 맞는 문구를 반환하세요.

</details>

<a name="q-07"></a>

## 07. 책갈피에 마지막으로 읽은 쪽 저장하기 · 중

시작 파일: [Main.java](07/Main.java)

### 시작 코드와 입력

`Bookmark book`의 `save`와 `page()` 호출을 유지하세요.

### 실습 문제

Bookmark는 마지막으로 읽은 쪽을 기억합니다. 처음은 1쪽입니다. save(p)는 p가 1 이상일 때만 쪽수를 바꾸고, page()는 현재 쪽수를 돌려줍니다. 18쪽 저장 후 실수로 0쪽을 저장해도 18이 출력되어야 합니다.

#### 예상 결과

```text
18
```

<details>
<summary>힌트 1</summary>

객체가 기억할 값은 지역 변수 대신 필드에 두세요.

</details>

<details>
<summary>힌트 2</summary>

유효하지 않은 쪽수를 받으면 필드를 그대로 두세요.

</details>

<a name="q-08"></a>

## 08. 찍은 순서대로 사진에 번호 매기기 · 중

시작 파일: [Main.java](08/Main.java)

### 시작 코드와 입력

`Photo`의 `count`는 발급 횟수, `number`는 사진마다 저장되는 번호입니다.

### 실습 문제

새 사진을 찍을 때마다 1번부터 차례로 번호를 붙이려는데 두 장 모두 1번으로 나옵니다. Photo의 필드 선언 한 곳을 고치세요. 세 번째 사진이 생겨도 첫 사진은 1번이어야 합니다. 번호를 출력하는 순서가 달라져도 각 사진의 번호는 같습니다.

#### 예상 결과

```text
1번 사진
2번 사진
```

<details>
<summary>힌트 1</summary>

지금은 새 사진을 만들 때 카운터도 0에서 다시 시작합니다.

</details>

<details>
<summary>힌트 2</summary>

모든 사진이 함께 쓰는 값과 한 장에만 붙는 값을 구별하세요.

</details>

<a name="q-09"></a>

## 09. 다른 패키지에서 날씨 문구 불러오기 · 중

시작 파일: [Main.java](09/Main.java) · [weather/Icon.java](09/weather/Icon.java)

### 시작 코드와 입력

`Main.java`와 `weather/Icon.java`가 들어 있는 해당 문제 폴더에서 시작하세요.

### 실습 문제

이 문제 폴더에서 `Main.java`와 `weather/Icon.java`를 여세요. Icon에 weather 패키지를 선언하고 Main에서 Icon을 import하세요. label()을 호출해 ‘맑음’을 출력합니다. 로컬 경로에서는 JDK 21 터미널에서 해당 문제 폴더로 이동해 javac -encoding UTF-8 -d . weather/Icon.java Main.java를 실행한 뒤 java Main으로 확인하세요.

#### 예상 결과

```text
맑음
```

<details>
<summary>힌트 1</summary>

Icon.java 맨 위의 선언은 그 파일이 들어 있는 weather 폴더와 이름이 같아야 합니다.

</details>

<details>
<summary>힌트 2</summary>

Main에서는 패키지 이름과 클래스 이름을 점으로 이은 경로로 가져오세요.

</details>

<a name="q-10"></a>

## 10. 가족이 함께 쓰는 장보기 메모 복사하기 · 중

시작 파일: [Main.java](10/Main.java)

### 시작 코드와 입력

`Memo`의 생성자와 `read()`, `edit`, `copy()`를 사용합니다. `copy()`는 `Memo`를 반환합니다.

### 실습 문제

문자열 하나를 받는 Memo 생성자와 read(), edit(s), copy()를 작성하세요. read는 항목을 돌려주고 edit는 항목을 바꿉니다. copy는 같은 항목을 가진 새 메모를 반환합니다. 복사본을 ‘사과’로 바꿔도 원본에는 ‘우유’가 남아야 합니다. 항목은 private 필드에 저장하세요.

#### 예상 결과

```text
우유 / 사과
```

<details>
<summary>힌트 1</summary>

this를 반환하면 두 변수가 같은 메모를 가리킵니다.

</details>

<details>
<summary>힌트 2</summary>

현재 항목을 생성자에 넘겨 별도 Memo를 만드세요.

</details>

<a name="q-11"></a>

## 11. 집중 타이머 설정하기 · 중

시작 파일: [Main.java](11/Main.java)

### 시작 코드와 입력

`FocusTimer` 생성자, `set(int minutes)`, `minutes()`를 사용합니다.

### 실습 문제

집중 시간은 1~60분입니다. FocusTimer(int minutes)로 처음 만들 때 범위를 벗어나면 25분으로 시작하세요. 이미 만든 타이머에서 set(int minutes)로 시간을 바꿀 때 범위를 벗어나면 마지막 설정을 유지합니다. minutes()는 현재 시간을 돌려줍니다. 생성자와 setter가 같은 범위 규칙을 쓰도록 구현하세요.

#### 예상 결과

```text
25분
60분
```

<details>
<summary>힌트 1</summary>

0분으로 처음 만든 경우와 60분으로 사용하다가 0분을 요청한 경우에 남을 시간이 다릅니다.

</details>

<details>
<summary>힌트 2</summary>

필드에 기본값을 주고 생성자에서도 설정 메서드를 호출해 보세요.

</details>

<a name="q-12"></a>

## 12. 사용한 쿠폰 한 장만 취소하기 · 중

시작 파일: [Main.java](12/Main.java)

### 시작 코드와 입력

예시의 `Coupon a`, `Coupon b`는 서로 다른 두 장입니다.

### 실습 문제

Coupon은 처음에는 사용 전입니다. use()는 처음 쓸 때 true, 이미 쓴 뒤에는 false를 반환합니다. cancel()은 해당 쿠폰을 다시 사용할 수 있게 합니다. 쿠폰 두 장 중 하나를 취소한 뒤 두 장의 사용 결과를 출력하세요.

#### 예상 결과

```text
true / false
```

<details>
<summary>힌트 1</summary>

상태는 쿠폰 한 장에 속합니다.

</details>

<details>
<summary>힌트 2</summary>

use에서는 상태를 바꾸기 전에 이미 썼는지 확인하세요.

</details>

<a name="q-13"></a>

## 13. 이름이 같은 두 알람 중 하나만 켜기 · 중

시작 파일: [Main.java](13/Main.java)

### 시작 코드와 입력

`Alarm[] alarms`, `int id`를 받는 `enable`과 각 알람의 `label()` 호출을 유지하세요.

### 실습 문제

‘기상’ 알람이 두 개 있습니다. 각 Alarm은 고유한 정수 ID와 이름을 가지며 처음에는 꺼져 있습니다. Main의 enable(Alarm[] alarms, int id)는 ID가 일치하는 알람만 켭니다. 없는 ID면 어떤 알람도 바꾸지 마세요. 각 알람의 label()은 ‘ID 이름 상태’ 형식의 문자열을 반환합니다. 예시에서는 72번과 없는 99번을 차례로 켜 보세요.

#### 예상 결과

```text
41 기상 꺼짐
72 기상 켜짐
```

<details>
<summary>힌트 1</summary>

같은 이름의 두 알람을 구별하려면 어느 필드를 비교해야 할까요?

</details>

<details>
<summary>힌트 2</summary>

배열의 객체를 하나씩 확인하고 찾은 객체의 상태만 바꾸세요.

</details>

<a name="q-14"></a>

## 14. 도서관 대기표 번호 발급하기 · 상

시작 파일: [Main.java](14/Main.java)

### 시작 코드와 입력

`Ticket`의 `number()`, `issued()`, `activeCount()`, `giveBack()`을 호출하는 기존 예시를 유지하세요.

### 실습 문제

도서관 대기표 Ticket을 만들 때마다 1부터 차례로 번호를 발급하세요. number()는 해당 표의 번호, issued()는 누적 발급 장수, activeCount()는 아직 반납하지 않은 장수를 반환합니다. 첫 발급 전 두 장수는 모두 0입니다.

giveBack()으로 표를 반납합니다. 같은 표를 여러 번 반납해도 유효 장수는 한 번만 줄고, 반납한 번호는 재사용하지 않습니다. 확인 코드처럼 두 장을 발급하고 첫 표를 두 번 반납한 뒤 한 장 더 발급하세요. 새 표의 번호와 유효 장수를 마지막 줄에 출력하세요.

#### 예상 결과

```text
1, 2
2장
3번 / 유효 2장
```

<details>
<summary>힌트 1</summary>

발급 장수는 모든 표가 공유하지만 받은 번호는 표마다 다릅니다.

</details>

<details>
<summary>힌트 2</summary>

각 표에 반납 여부를 저장하세요. 누적 발급 장수와 유효 장수 중 어느 값이 첫 반납 때 줄어드는지 생각해 보세요.

</details>

<a name="q-15"></a>

## 15. 미룬 알람의 이전 알림 무시하기 · 도전

시작 파일: [Main.java](15/Main.java)

### 시작 코드와 입력

`Alarm`의 `snooze`와 `deliver(target, ticket)`를 수정하고, 학생 반례는 `Checks.java`에 추가하세요.

### 실습 문제

사용자가 알람을 5분 미뤘는데 이전 예약의 알림도 울립니다. 시작 파일은 각 알람에 고유 ID와 예약 번호를 둡니다. 처음 예약 번호는 0입니다. snooze()는 해당 알람만 5분 미루고 예약 번호를 1 올립니다. 시각은 자정을 지나면 0분부터 셉니다.

deliver(target, ticket)은 ID와 현재 예약 번호가 모두 맞고 그 예약이 아직 울리지 않았을 때만 true입니다. 잘못된 요청은 상태를 바꾸지 않습니다. 객체 두 개가 같은 예약 번호를 쓸 수 있습니다. 기존 코드를 고치고, Checks.java에 오래된 알림과 새 알림의 도착 순서를 바꾼 반례를 추가하세요.

#### 예상 결과

```text
3분
false
true
false
```

<details>
<summary>힌트 1</summary>

23:58 알람을 미룬 직후, 예약 0의 알림이 먼저 온 경우와 예약 1의 알림이 먼저 온 경우를 비교하세요.

</details>

<details>
<summary>힌트 2</summary>

예약 번호는 알람별로 쓰입니다. 울렸다는 상태의 유효 기간과, 무시한 요청이 바꾸면 안 되는 필드를 정하세요.

</details>
