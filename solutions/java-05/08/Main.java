import java.util.List;
public class Main {
    public static void main(String[] args) {
        var prices = List.of(9999, 10000, 8000, 20000);
        var sale = prices.stream()
                .filter(price -> price >= 10000)
                .map(price -> price - 1000)
                .toList();
        System.out.println(sale);
        System.out.println(prices);
    }
}
