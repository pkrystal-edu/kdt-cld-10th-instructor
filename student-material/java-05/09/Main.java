import java.util.*;
public class Main {
    public static void main(String[] args) {
        var items = List.of(new Item("우유", 3000), new Item("두부", 3000),
                new Item("식빵", 4500));
        // TODO 가격 내림차순, 같은 가격은 이름 오름차순으로 출력하세요.
    }
}
class Item {
    String name; int won;
    Item(String name, int won) { this.name = name; this.won = won; }
}
