public class Main {
    public static void main(String[] args) {
        Contact mom = new Contact();
        mom.name = "엄마";
        // TODO 연락처에 전화번호를 저장하세요.
        System.out.println(mom.name + " " + mom.phone);
    }
}
class Contact {
    String name;
    String phone;
}
