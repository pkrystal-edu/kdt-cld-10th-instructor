class Coupon {
    // TODO
}
public class Main {
    public static void main(String[] args) {
        Coupon a = new Coupon(), b = new Coupon();
        a.use(); b.use(); a.cancel();
        System.out.println(a.use() + " / " + b.use());
    }
}
