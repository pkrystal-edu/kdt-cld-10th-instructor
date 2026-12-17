import java.util.List;
public class Main {
    public static void main(String[] args) {
        List<Snack> basket = List.of(new Bread(), new Drink(), new Drink());
        int total = 0;
        for (Snack snack : basket) total += snack.price();
        System.out.println(total + "원");
    }
}
interface Snack { int price(); }
class Bread implements Snack {
    public int price() { return 1800; }
}
class Drink implements Snack {
    public int price() { return 1200; }
}
