import java.util.*;
class Ledger {
    final Map<String,Integer> balances = new HashMap<>(Map.of("A",3000,"B",2000));
    record Receipt(String bill, int won, String reply) {}
    int total() {
        return balances.values().stream().mapToInt(Integer::intValue).sum();
    }
    private final Map<String,Receipt> history = new HashMap<>();
    String cancel(String key, String bill, int won) {
        Receipt old = history.get(key);
        if (old != null) {
            if (old.bill().equals(bill) && old.won() == won) return old.reply();
            return "충돌";
        }
        Integer left = balances.get(bill);
        String reply = "거절";
        if (left != null && won > 0 && won <= left) {
            balances.put(bill, left - won);
            reply = "승인 " + (left - won);
        }
        history.put(key, new Receipt(bill, won, reply));
        return reply;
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
