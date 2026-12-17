public class Main {
    public static void main(String[] args) {
        send(new ShippingNotice(), "운동화");
        send(new ArrivalNotice(), "운동화");
    }
    static void send(Notice notice, String item) {
        System.out.println(notice.show(item));
    }
}
interface Notice { String show(String item); }
class ShippingNotice implements Notice {
    public String show(String item) { return item + " 배송이 시작됐어요."; }
}
class ArrivalNotice implements Notice {
    public String show(String item) { return item + " 배송이 완료됐어요."; }
}
