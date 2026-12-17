import java.util.*;
public class Main {
    public static void main(String[] args) {
        report(List.of(" 커피 ,2500", "간식,?", "점심,8000"));
    }
    static void report(List<String> rows) {
        long total = 0;
        int highest = -1;
        Optional<String> top = Optional.empty();
        var errors = new ArrayList<Integer>();
        for (int i = 0; i < rows.size(); i++) {
            String[] pair = rows.get(i).split(",", -1);
            try {
                if (pair.length != 2 || pair[0].isBlank())
                    throw new IllegalArgumentException();
                int won = Integer.parseInt(pair[1].strip());
                if (won < 0) throw new IllegalArgumentException();
                total += won;
                if (won > highest) {
                    highest = won;
                    top = Optional.of(pair[0].strip());
                }
            } catch (IllegalArgumentException e) { errors.add(i + 1); }
        }
        System.out.println("합계 " + total + "원");
        System.out.println("가장 큰 지출: " + top.orElse("없음"));
        System.out.println("확인할 줄: " + errors);
    }
}
