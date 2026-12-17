import java.util.List;
class Rule {
    final int priority, minimum, fee;
    Rule(int p, int m, int f) { priority=p; minimum=m; fee=f; }
    boolean applies(int amount) { return amount >= minimum; }
}
public class Main {
    static String choose(List<Rule> rules, int amount) {
        for (Rule r : rules) {
            if (r.applies(amount)) return r.fee + "원";
        }
        return "적용 불가";
    }
    public static void main(String[] args) {
        Rule basic = new Rule(1, 0, 3000), free = new Rule(2, 10000, 0);
        Rule other = new Rule(2, 0, 500);
        System.out.println(choose(List.of(basic, free), 10000));
        System.out.println(choose(List.of(free, basic), 10000));
        System.out.println(choose(List.of(basic, free, other), 10000));
    }
}
