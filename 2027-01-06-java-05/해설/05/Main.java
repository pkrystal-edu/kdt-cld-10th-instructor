public class Main {
    public static void main(String[] args) {
        for (boolean used : new boolean[]{true, false}) {
            try { System.out.println(apply(used)); }
            catch (UsedCoupon e) { System.out.println("이미 사용한 쿠폰이에요."); }
        }
    }
    static String apply(boolean used) {
        if (used) throw new UsedCoupon();
        return "할인 적용";
    }
}
class UsedCoupon extends RuntimeException {}
