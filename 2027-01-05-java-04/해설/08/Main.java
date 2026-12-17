public class Main {
    public static void main(String[] args) {
        var queue = new java.util.ArrayList<>(java.util.List.of("달", "별", "달"));
        String cancel = "달";
        boolean removed = queue.remove(cancel);
        System.out.println(removed ? "취소" : "곡 없음");
        System.out.println(queue);
    }
}
