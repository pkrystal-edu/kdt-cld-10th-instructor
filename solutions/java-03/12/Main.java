class Coupon {
    private boolean used;
    boolean use() {
        if (used) return false;
        used = true;
        return true;
    }
    void cancel() { used = false; }
}
public class Main {
    public static void main(String[] args) {
        Coupon a = new Coupon(), b = new Coupon();
        a.use(); b.use(); a.cancel();
        System.out.println(a.use() + " / " + b.use());
    }
}
