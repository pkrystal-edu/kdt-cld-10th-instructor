public class Main {
    public static void main(String[] args) {
        var cart = java.util.List.of("우유", "빵", "우유", "달걀");
        var sold = java.util.Set.of("빵", "달걀");
        var available = new java.util.ArrayList<String>();
        for (String item : cart) {
            if (!sold.contains(item)) available.add(item);
        }
        System.out.println(available);
        System.out.println(cart);
    }
}
