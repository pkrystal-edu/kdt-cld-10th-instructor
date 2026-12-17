public class Main {
    public static void main(String[] args) {
        for (boolean used : new boolean[]{true, false}) {
            try { System.out.println(apply(used)); }
            catch (UsedCoupon e) { System.out.println("이미 사용한 쿠폰이에요."); }
        }
    }
    static String apply(boolean used) {
        // TODO 사용한 쿠폰의 예외와 새 쿠폰의 반환값을 작성하세요.
        return "";
    }
}
// TODO UsedCoupon 예외 클래스를 정의하세요.
