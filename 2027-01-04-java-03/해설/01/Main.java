public class Main {
    public static void main(String[] args) {
        Contact mom = new Contact();
        mom.name = "엄마";
        mom.phone = "010-0000-0000";
        System.out.println(mom.name + " " + mom.phone);
    }
}
class Contact {
    String name;
    String phone;
}
