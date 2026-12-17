public class Main {
    public static void main(String[] args) {
        CoffeeCoupon first = new CoffeeCoupon("동네카페");
        CoffeeCoupon second = new CoffeeCoupon("골목커피");
        System.out.println(first.shop() + " 음료 쿠폰");
        System.out.println(second.shop() + " 음료 쿠폰");
    }
}
class Coupon {
    private final String name;
    Coupon(String name) { this.name = name; }
    String shop() { return name; }
}
class CoffeeCoupon extends Coupon {
    CoffeeCoupon(String name) { super(name); }
}
