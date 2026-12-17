import java.util.*;
public class Main {
    public static void main(String[] args) {
        showMax(List.of("700", "20", "900", "-1"));
        showMax(List.of("무료", "0", "-1"));
        showMax(List.of("미입력", "-1"));
    }
    static void showMax(List<String> rows) {
        var values = new ArrayList<Integer>();
        for (String row : rows) {
            try {
                int won = Integer.parseInt(row);
                if (won >= 0) values.add(won);
            } catch (NumberFormatException ignored) { }
        }
        var max = values.stream().max(Integer::compareTo);
        System.out.println(max.map(n -> n + "원").orElse("결제 기록 없음"));
    }
}
