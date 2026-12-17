public class Main {
    public static void main(String[] args) {
        Contact contact = new Contact();
        contact.name = "지민";
        Contact favorite = contact;
        favorite.name = "지민 언니";
        System.out.println(contact.name);
    }
}
class Contact {
    String name;
}
