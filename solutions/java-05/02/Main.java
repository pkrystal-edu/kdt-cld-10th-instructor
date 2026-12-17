import java.util.*;
public class Main {
    public static void main(String[] args) {
        System.out.println(firstMilk(List.of("식빵", "저지방 우유", "딸기 우유"))
                .orElse("담은 우유가 없어요."));
        var empty = firstMilk(List.of("달걀"));
        System.out.println(empty.orElse("담은 우유가 없어요."));
        System.out.println(empty.isEmpty());
    }
    static Optional<String> firstMilk(List<String> items) {
        return items.stream().filter(s -> s.contains("우유")).findFirst();
    }
}
