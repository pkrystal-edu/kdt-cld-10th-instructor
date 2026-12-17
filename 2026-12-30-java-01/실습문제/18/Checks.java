public class Checks {
    static void same(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("기대 " + expected + " / 실제 " + actual);
        }
    }
    public static void main(String[] args) {
        same(333L, Main.refund(1000, 3, 0, 1));
        same(667L, Main.refund(1000, 3, 1, 2));
        same(0L, Main.refund(0, 3, 0, 1));
        same(-1L, Main.refund(1000, 3, 2, Integer.MAX_VALUE));
        same(20000L, Main.refund(2000000000, 100000, 99999, 1));
        // TODO 문제에서 요청한 반례를 한 가지 추가하세요.
        System.out.println("검사 통과");
    }
}
