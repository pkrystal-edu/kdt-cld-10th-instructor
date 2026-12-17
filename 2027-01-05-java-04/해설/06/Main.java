import java.util.*;
public class Main {
    public static void main(String[] args) {
        var counts = new TreeMap<String, Integer>();
        for (String lunch : List.of("김밥", "비빔밥", "김밥")) {
            counts.put(lunch, counts.getOrDefault(lunch, 0) + 1);
        }
        for (String food : counts.keySet()) {
            System.out.println(food + " " + counts.get(food) + "번");
        }
    }
}
