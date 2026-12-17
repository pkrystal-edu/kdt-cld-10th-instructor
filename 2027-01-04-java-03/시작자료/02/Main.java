public class Main {
    public static void main(String[] args) {
        Contact contact = new Contact();
        contact.name = "지민";
        Contact favorite = new Contact(); // TODO 같은 연락처를 가리키게 하세요.
        favorite.name = "지민 언니";
        System.out.println(contact.name);
    }
}
class Contact {
    String name;
}
