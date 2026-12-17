# Java 5 · 예외 · 람다 · 스트림

각 문제는 독립된 연습입니다. 같은 이름의 `Main.java`가 여러 개이므로 IntelliJ에서 **해당 문제 폴더만** 별도로 열고 JDK 21로 실행하세요. 표준 입력이 있는 문제는 실행 콘솔에 예시 값을 입력하세요. 출력에 안내 문구를 추가하지 않습니다.

## 문제 목록

- [01. 한 번에 만 원 이상 쓴 결제 찾기](#q-01) · 하
- [02. 장보기 목록에서 우유 찾기](#q-02) · 하
- [03. 간식비 메모에서 지출 합계 구하기](#q-03) · 중
- [04. 배달비를 둘이 나눠 내기](#q-04) · 중
- [05. 이미 쓴 영화 쿠폰 처리하기](#q-05) · 중
- [06. 결제 금액으로 알림 문구 만들기](#q-06) · 중
- [07. 끊긴 다운로드 한 번만 다시 시도하기](#q-07) · 중
- [08. 할인 대상 상품의 결제 금액 구하기](#q-08) · 중
- [09. 영수증 항목을 가격순으로 정렬하기](#q-09) · 중
- [10. 읽지 않은 알림 제목 세 개 고르기](#q-10) · 중
- [11. 검색 결과가 없을 때 안내문 바꾸기](#q-11) · 중
- [12. 가장 큰 결제 금액 찾기](#q-12) · 중
- [13. 파일에서 장보기 항목 수 세기](#q-13) · 상
- [14. 하루 지출 정산하기](#q-14) · 상
- [15. 두 번 들어온 모임비 취소 요청 처리하기](#q-15) · 도전

<a name="q-01"></a>

## 01. 한 번에 만 원 이상 쓴 결제 찾기 · 하

시작 파일: [Main.java](01/Main.java)

### 시작 코드와 입력

`Predicate<Integer> overBudget`에 람다를 넣습니다.

### 실습 문제

결제 한 건의 금액이 10,000원 이상이면 true를 반환하는 람다를 Predicate<Integer>에 저장하세요. 9,900원과 10,000원을 차례로 검사해 두 결과를 한 줄씩 출력하세요.

#### 예상 결과

```text
false
true
```

<details>
<summary>힌트 1</summary>

기준 금액인 10,000원을 쓴 경우에도 조건을 만족합니다.

</details>

<details>
<summary>힌트 2</summary>

Predicate의 test에 결제 금액을 넘기세요.

</details>

<a name="q-02"></a>

## 02. 장보기 목록에서 우유 찾기 · 하

시작 파일: [Main.java](02/Main.java)

### 시작 코드와 입력

`found`와 `empty`는 예시 검색 결과입니다. `firstMilk`를 바꾸지 마세요.

### 실습 문제

아래 firstMilk는 이름에 ‘우유’가 들어간 첫 상품을 Optional로 돌려줍니다. 이 메서드를 그대로 쓰고 main을 완성하세요. 첫 목록에서는 이름에 ‘우유’가 들어간 첫 상품명을 출력합니다. 둘째 목록에서는 ‘담은 우유가 없어요.’를 출력한 뒤, 같은 검색 결과가 비었는지 true 또는 false로 한 번 더 출력하세요. 둘째 목록을 두 번 검색하지 마세요.

#### 예상 결과

```text
저지방 우유
담은 우유가 없어요.
true
```

<details>
<summary>힌트 1</summary>

검색 결과가 비어 있을 때 화면에 보낼 문구는 호출하는 쪽에서 정할 수 있습니다.

</details>

<details>
<summary>힌트 2</summary>

orElse와 isEmpty를 같은 Optional 값에 적용해 보세요.

</details>

<a name="q-03"></a>

## 03. 간식비 메모에서 지출 합계 구하기 · 중

시작 파일: [Main.java](03/Main.java)

### 시작 코드와 입력

`String[] notes`는 결제 금액 문자열과 미확인 항목이 섞인 배열입니다.

### 실습 문제

간식비 메모에는 금액과 아직 확인하지 못한 글이 섞여 있습니다. Integer.parseInt로 읽을 수 있는 항목은 합산하고, 읽을 수 없는 항목은 건수만 세세요. 각 금액이 int에 들어가도 합은 21억 원을 넘을 수 있습니다. 합계와 확인이 필요한 건수를 한 줄씩 출력하세요.

#### 예상 결과

```text
합계 2500000000원
확인 필요 1건
```

<details>
<summary>힌트 1</summary>

한 줄의 금액이 들어갈 자료형과 여러 줄을 합친 금액이 들어갈 자료형을 따로 골라 보세요.

</details>

<details>
<summary>힌트 2</summary>

정수 변환에 실패하면 건수를 늘리고 다음 항목을 읽으세요.

</details>

<a name="q-04"></a>

## 04. 배달비를 둘이 나눠 내기 · 중

시작 파일: [Main.java](04/Main.java)

### 시작 코드와 입력

`myShare(int fee)`는 정수 금액을 반환합니다.

### 실습 문제

myShare(int fee)는 두 사람이 배달비를 나눌 때 내가 낼 금액을 반환합니다. 반으로 나누고 남는 1원은 내가 냅니다. 음수면 IllegalArgumentException을 던지세요. -100원과 3,001원을 차례로 넣어 첫 경우에는 ‘금액을 확인해 주세요.’를, 둘째 경우에는 내 몫을 출력하세요.

#### 예상 결과

```text
금액을 확인해 주세요.
1501원
```

<details>
<summary>힌트 1</summary>

나누기 전에 배달비가 음수인지 먼저 확인하세요.

</details>

<details>
<summary>힌트 2</summary>

정수 나눗셈의 나머지를 내 몫에 더하면 됩니다.

</details>

<a name="q-05"></a>

## 05. 이미 쓴 영화 쿠폰 처리하기 · 중

시작 파일: [Main.java](05/Main.java)

### 시작 코드와 입력

`static String apply(boolean used)`와 `UsedCoupon` 이름을 유지하세요.

### 실습 문제

영화 쿠폰을 적용하는 apply(boolean used)를 작성하세요. 이미 쓴 쿠폰이면 직접 정의한 UsedCoupon 예외를 던지고, 새 쿠폰이면 ‘할인 적용’을 반환합니다. 사용한 쿠폰과 새 쿠폰을 차례로 넣어 보세요. 예외를 받으면 ‘이미 사용한 쿠폰이에요.’를 출력하세요.

#### 예상 결과

```text
이미 사용한 쿠폰이에요.
할인 적용
```

<details>
<summary>힌트 1</summary>

이미 쓴 쿠폰이라는 뜻을 담은 예외 클래스 UsedCoupon을 선언해 보세요.

</details>

<details>
<summary>힌트 2</summary>

호출하는 쪽에서는 UsedCoupon만 잡습니다.

</details>

<a name="q-06"></a>

## 06. 결제 금액으로 알림 문구 만들기 · 중

시작 파일: [Main.java](06/Main.java)

### 시작 코드와 입력

`send(int won, Consumer<String> target)`을 작성하고, 예시의 `saved` 목록을 사용합니다.

### 실습 문제

결제 문구를 만드는 규칙은 같지만 보낼 곳은 다릅니다. Main에 send(int won, Consumer<String> target)을 작성하세요. Function<Integer, String>으로 ‘금액원 결제’ 문구를 만들고 target에 한 번 전달합니다. 첫 결제는 콘솔로, 둘째 결제는 목록으로 보내세요. 마지막에 목록을 출력해 들어간 문구를 확인하세요.

#### 예상 결과

```text
1800원 결제
[4200원 결제]
```

<details>
<summary>힌트 1</summary>

문구를 만든 뒤 출력할지 저장할지는 누가 정하나요?

</details>

<details>
<summary>힌트 2</summary>

Function.apply의 반환값을 Consumer.accept에 전달하세요.

</details>

<a name="q-07"></a>

## 07. 끊긴 다운로드 한 번만 다시 시도하기 · 중

시작 파일: [Main.java](07/Main.java)

### 시작 코드와 입력

`failures`는 실패할 횟수입니다. `download()`의 예외 처리를 작성하세요.

### 실습 문제

download()는 연결이 끊기면 IOException을 던집니다. 첫 시도가 실패하면 딱 한 번 더 시도하세요. 성공하면 ‘완료’, 두 번 모두 실패하면 ‘나중에 다시 시도’를 출력하고, 둘째 줄에는 총 시도 횟수를 표시하세요. failures를 0, 1, 2로 바꿔 보세요.

#### 예상 결과

```text
완료
2회
```

<details>
<summary>힌트 1</summary>

성공한 호출 다음에는 더 이상 시도하지 않아야 합니다.

</details>

<details>
<summary>힌트 2</summary>

반복 횟수를 두 번으로 제한하고 두 번째 catch에서만 실패 안내를 출력하세요.

</details>

<a name="q-08"></a>

## 08. 할인 대상 상품의 결제 금액 구하기 · 중

시작 파일: [Main.java](08/Main.java)

### 시작 코드와 입력

`prices`는 원래 상품 가격 목록입니다. 결과는 새 목록에 담습니다.

### 실습 문제

상품 가격이 [9999, 10000, 8000, 20000]원입니다. 10000원 이상인 상품만 골라 1000원씩 할인하고 새 목록에 담으세요. 첫 줄에는 할인가 목록, 둘째 줄에는 원래 가격 목록을 출력하세요. 두 목록 모두 장바구니에 담은 순서대로 표시합니다.

#### 예상 결과

```text
[9000, 19000]
[9999, 10000, 8000, 20000]
```

<details>
<summary>힌트 1</summary>

10000원짜리 상품도 할인 대상에 들어가는지 먼저 확인하세요.

</details>

<details>
<summary>힌트 2</summary>

stream의 filter 다음에 map을 사용하세요.

</details>

<a name="q-09"></a>

## 09. 영수증 항목을 가격순으로 정렬하기 · 중

시작 파일: [Main.java](09/Main.java)

### 시작 코드와 입력

`items`는 `Item` 목록입니다. 정렬 후 이름만 출력하세요.

### 실습 문제

영수증에 우유 3,000원, 두부 3,000원, 식빵 4,500원이 적혀 있습니다. 비싼 상품부터 정렬하되, 가격이 같으면 이름의 가나다순으로 놓으세요. 정렬한 상품 이름만 한 줄씩 출력하세요.

#### 예상 결과

```text
식빵
두부
우유
```

<details>
<summary>힌트 1</summary>

금액 기준과 이름 기준의 정렬 방향이 다릅니다.

</details>

<details>
<summary>힌트 2</summary>

금액 비교에만 reversed()를 적용한 뒤 이름 비교를 연결하세요.

</details>

<a name="q-10"></a>

## 10. 읽지 않은 알림 제목 세 개 고르기 · 중

시작 파일: [Main.java](10/Main.java)

### 시작 코드와 입력

`notes`는 알림 문자열 목록입니다. 원본과 결과를 구분하세요.

### 실습 문제

알림 문자열은 맨 앞에 ‘새:’ 또는 ‘읽음:’이 붙습니다. 목록을 받은 순서대로 새 알림만 골라 접두어를 뺀 제목을 최대 세 개 출력하세요. 제목이 같아도 서로 다른 알림입니다. 스트림으로 결과 목록을 만들고 원본 목록은 보존하세요.

#### 예상 결과

```text
[사진, 사진, 약속]
```

<details>
<summary>힌트 1</summary>

목록의 첫 세 개와 새 알림의 첫 세 개는 다를 수 있습니다.

</details>

<details>
<summary>힌트 2</summary>

filter 다음에 limit를 두고, 접두어를 뗄 때 첫 두 글자를 건너뛰세요.

</details>

<a name="q-11"></a>

## 11. 검색 결과가 없을 때 안내문 바꾸기 · 중

시작 파일: [Main.java](11/Main.java)

### 시작 코드와 입력

`titles`는 제목 목록, `String query`는 검색어입니다.

### 실습 문제

도서 제목의 앞뒤 공백을 지운 뒤 검색어가 포함된 첫 제목을 찾으세요. 검색어는 비어 있지 않습니다. 결과가 없으면 ‘검색 결과 없음’을 출력합니다. 입력 순서는 유지하고, 스트림의 findFirst와 Optional을 사용하세요.

#### 예상 결과

```text
저녁 산책
```

<details>
<summary>힌트 1</summary>

일치하는 결과가 두 개여도 먼저 들어온 것이 답입니다.

</details>

<details>
<summary>힌트 2</summary>

findFirst가 비어 있을 때 돌려줄 문자열을 orElse에 쓰세요.

</details>

<a name="q-12"></a>

## 12. 가장 큰 결제 금액 찾기 · 중

시작 파일: [Main.java](12/Main.java)

### 시작 코드와 입력

`static void showMax(java.util.List<String> rows)`를 작성하고 기존 호출을 유지하세요.

### 실습 문제

결제 메모 한 묶음에서 0 이상의 int로 읽을 수 있는 금액만 골라 가장 큰 금액을 ‘N원’으로 출력하세요. 음수와 글은 건너뜁니다. 유효한 값이 없으면 ‘결제 기록 없음’을 출력합니다. Main에 static void showMax(java.util.List<String> rows)를 작성해 세 묶음을 각각 처리하세요. 결제액 0원과 결제 기록 없음은 다른 결과입니다.

#### 예상 결과

```text
900원
0원
결제 기록 없음
```

<details>
<summary>힌트 1</summary>

확인할 수 있는 금액이 0원인 경우와 금액을 하나도 읽지 못한 경우를 구분하세요.

</details>

<details>
<summary>힌트 2</summary>

유효한 값만 남긴 뒤 max 결과가 비었는지 확인하세요.

</details>

<a name="q-13"></a>

## 13. 파일에서 장보기 항목 수 세기 · 상

시작 파일: [Main.java](13/Main.java) · [groceries.txt](13/groceries.txt) · [bad-utf8.txt](13/bad-utf8.txt)

### 시작 코드와 입력

`readList(String name)`에 파일 이름이 들어옵니다. `Main.java`, `groceries.txt`, `bad-utf8.txt`는 같은 문제 폴더에 있습니다. `no-list.txt`는 만들지 않습니다.

### 실습 문제

IntelliJ의 실행 설정에서 작업 폴더를 이 문제 폴더로 지정하세요. Main에 readList(String name)을 작성해 UTF-8 파일을 끝까지 읽고 줄 수를 출력하세요. groceries.txt에는 우유와 식빵이 한 줄씩 있습니다. no-list.txt는 없는 파일이고 bad-utf8.txt는 UTF-8로 읽을 수 없는 파일입니다. 아래 세 호출이 각각 한 줄씩 예시와 같은 결과를 내야 합니다.

#### 예상 결과

```text
살 것 2개
목록이 없어요.
목록을 읽을 수 없어요.
```

<details>
<summary>힌트 1</summary>

파일이 없는 경우는 다른 읽기 오류보다 먼저 구분하세요.

</details>

<details>
<summary>힌트 2</summary>

Files.newBufferedReader로 열고 try-with-resources로 닫습니다. 다음 줄을 읽을 때도 예외가 날 수 있습니다.

</details>

<a name="q-14"></a>

## 14. 하루 지출 정산하기 · 상

시작 파일: [Main.java](14/Main.java)

### 시작 코드와 입력

`report`가 `rows` 목록을 받아 처리합니다. 예시에 있는 출력 순서를 유지하세요.

### 실습 문제

가계부 한 줄에는 ‘항목,금액’이 적혀 있습니다. 두 칸의 앞뒤 공백을 지우세요. 칸이 정확히 두 개가 아니거나, 항목이 비었거나, 금액이 0 이상의 int로 읽히지 않으면 줄 번호(1부터 시작)만 기록하고 다음 줄로 넘어가세요. 총지출, 금액이 가장 큰 항목, 확인할 줄 번호 목록을 예시처럼 세 줄로 출력하세요. 가장 큰 금액이 같으면 먼저 적은 항목을 고르고, 유효한 결제가 없으면 항목명에 ‘없음’을 표시하세요.

#### 예상 결과

```text
합계 10500원
가장 큰 지출: 점심
확인할 줄: [2]
```

<details>
<summary>힌트 1</summary>

split(",", -1)을 쓰면 ‘간식,’처럼 마지막 칸이 비어 있는 줄도 확인할 수 있습니다.

</details>

<details>
<summary>힌트 2</summary>

합계에는 long을 쓰세요. 쿠폰으로 0원을 결제한 날과 결제 내역이 없는 날의 결과가 어떻게 달라야 할지도 생각해 보세요.

</details>

<a name="q-15"></a>

## 15. 두 번 들어온 모임비 취소 요청 처리하기 · 도전

시작 파일: [Main.java](15/Main.java)

### 시작 코드와 입력

`Ledger.cancel(String key, String bill, int won)`과 `int total()`을 사용하세요. 추가 사례는 `Checks.java`에 작성합니다.

### 실습 문제

모임비를 부분취소한 뒤 응답이 끊겨 같은 요청이 재전송됐습니다. 시작 파일에는 결제 A 3,000원과 B 2,000원이 있습니다. cancel(key, bill, won)은 요청 번호·결제 번호·취소액을 받습니다. 처음 보는 요청은 잔액에서 차감해 ‘승인 잔액’을 반환합니다. 없는 결제, 0 이하, 잔액 초과는 ‘거절’입니다.

같은 요청 번호와 같은 내용이면 첫 응답을 그대로 돌려주세요. 같은 번호로 결제 번호나 금액이 바뀌면 ‘충돌’입니다. 거절도 첫 응답이며 충돌은 기록을 덮지 않습니다. 서로 다른 요청 번호라면 같은 금액도 별개입니다. 마지막 줄에는 스트림으로 모든 결제의 남은 금액을 합산하세요. Checks.java에 다른 취소가 끼어든 뒤 첫 요청을 재전송하는 사례를 추가해 잔액과 응답을 각각 검증하세요.

#### 예상 결과

```text
승인 2000
승인 1000
승인 2000
총잔액 3000
```

<details>
<summary>힌트 1</summary>

A에서 이미 두 번 취소한 뒤 첫 요청을 다시 받았습니다. 이때 현재 잔액과 첫 요청 때 안내한 잔액은 서로 다릅니다.

</details>

<details>
<summary>힌트 2</summary>

요청 번호가 같아도 결제 번호와 취소액이 모두 같아야 재전송입니다. 거절된 첫 요청에도 나중에 대조할 정보가 필요합니다.

</details>
