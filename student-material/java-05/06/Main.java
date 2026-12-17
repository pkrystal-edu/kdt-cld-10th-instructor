public class Main {
    public static void main(String[] args) throws Exception {
        var saved = new java.util.ArrayList<String>();
        send(1800, System.out::println);
        send(4200, saved::add);
        System.out.println(saved);
    }
}
