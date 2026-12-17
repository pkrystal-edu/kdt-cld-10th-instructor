public class Checks {
    static void same(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("기대 " + expected + " / 실제 " + actual);
        }
    }
    public static void main(String[] args) {
        var a = new Rule(1,0,3000); var b = new Rule(3,10000,0);
        var c = new Rule(3,0,500);
        same("0원", Main.choose(java.util.List.of(a,b,b),10000));
        same("0원", Main.choose(java.util.List.of(b,a),10000));
        same("정책 충돌", Main.choose(java.util.List.of(b,c,a),10000));
        same("적용 불가", Main.choose(java.util.List.of(b),9999));
        var lowA = new Rule(1, 0, 2000);
        var lowB = new Rule(1, 0, 1000);
        var high = new Rule(2, 0, 500);
        same("500원", Main.choose(java.util.List.of(lowA, lowB, high), 10000));
        same("500원", Main.choose(java.util.List.of(high, lowB, lowA), 10000));
        System.out.println("검사 통과");
    }
}
