import java.util.function.*;
public class Main {
    public static void main(String[] args) {
        var saved = new java.util.ArrayList<String>();
        send(1800, System.out::println);
        send(4200, saved::add);
        System.out.println(saved);
    }
    static void send(int won, Consumer<String> target) {
        Function<Integer, String> receipt = value -> value + "원 결제";
        target.accept(receipt.apply(won));
    }
}
