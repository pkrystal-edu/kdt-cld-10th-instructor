public class Main {
    public static void main(String[] args) {
        boolean weekday = true, hasCoupon = true;
        int hour = 9;
        int price;
        if (weekday && hour < 10) price = 8000;
        else if (hour >= 21) price = 9000;
        else price = hasCoupon ? 10000 : 12000;
        System.out.println(price + "원");
    }
}
