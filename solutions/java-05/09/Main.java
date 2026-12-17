import java.util.*;
public class Main {
    public static void main(String[] args) {
        var items = List.of(new Item("우유", 3000), new Item("두부", 3000),
                new Item("식빵", 4500));
        items.stream().sorted(Comparator.comparingInt((Item i) -> i.won)
                .reversed().thenComparing(i -> i.name))
                .forEach(i -> System.out.println(i.name));
    }
}
class Item {
    String name; int won;
    Item(String name, int won) { this.name = name; this.won = won; }
}
