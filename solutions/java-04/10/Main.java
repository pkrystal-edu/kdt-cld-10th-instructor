public class Main {
    public static void main(String[] args) {
        var items = java.util.List.of("우유", "달걀", "우유", "두부", "달걀");
        var basket = new java.util.LinkedHashSet<String>(items);
        System.out.println(String.join(", ", basket));
    }
}
