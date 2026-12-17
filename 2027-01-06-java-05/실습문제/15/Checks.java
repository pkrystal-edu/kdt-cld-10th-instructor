public class Checks {
    static void same(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("기대 " + expected + " / 실제 " + actual);
        }
    }
    public static void main(String[] args) {
        var book = new Ledger();
        same("승인 2000",book.cancel("r1","A",1000));
        same("승인 2000",book.cancel("r1","A",1000));
        same("충돌",book.cancel("r1","B",1000));
        same("거절",book.cancel("r3","A",2500));
        same("충돌",book.cancel("r3","A",1));
        same("거절",book.cancel("r3","A",2500));
        same(2000,book.balances.get("B"));
        same(4000,book.total());
        // TODO 문제에서 요청한 반례를 한 가지 추가하세요.
        System.out.println("검사 통과");
    }
}
