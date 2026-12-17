import java.util.function.Predicate;
public class Main {
    public static void main(String[] args) {
        Predicate<Integer> overBudget = amount -> amount >= 10000;
        System.out.println(overBudget.test(9900));
        System.out.println(overBudget.test(10000));
    }
}
