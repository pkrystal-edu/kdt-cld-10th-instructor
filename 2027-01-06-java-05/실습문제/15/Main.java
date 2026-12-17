import java.util.*;
class Ledger {
    final Map<String,Integer> balances = new HashMap<>(Map.of("A",3000,"B",2000));
    record Receipt(String bill, int won, String reply) {}
    int total() { return 0; } // TODO 남은 금액을 스트림으로 합산하세요.
    String cancel(String key, String bill, int won) {
        Integer left = balances.get(bill);
        if (left == null || won <= 0 || won > left) return "거절";
        balances.put(bill, left - won);
        return "승인 " + (left - won);
    }
}
public class Main {
    public static void main(String[] args) {
        var book = new Ledger();
        System.out.println(book.cancel("r1","A",1000));
        System.out.println(book.cancel("r2","A",1000));
        System.out.println(book.cancel("r1","A",1000));
        System.out.println("총잔액 " + book.total());
    }
}
