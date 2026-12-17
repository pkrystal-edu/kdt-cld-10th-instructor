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
        long whole = Main.refund(1799, 4, 0, 4);
        long split = Main.refund(1799, 4, 0, 2)
            + Main.refund(1799, 4, 2, 1)
            + Main.refund(1799, 4, 3, 1);
        same(whole, split);
        System.out.println("검사 통과");
    }
}
