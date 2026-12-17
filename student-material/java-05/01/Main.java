import java.util.function.Predicate;
public class Main {
    public static void main(String[] args) {
        Predicate<Integer> overBudget = amount -> false; // TODO 만 원 이상인지 검사하세요.
        System.out.println(overBudget.test(9900));
        System.out.println(overBudget.test(10000));
    }
}
