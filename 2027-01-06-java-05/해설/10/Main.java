public class Main {
    public static void main(String[] args) {
        var notes = java.util.List.of("읽음:약속", "새:사진", "새:사진",
                "읽음:택배", "새:약속", "새:편지");
        var titles = notes.stream()
            .filter(s -> s.startsWith("새:"))
            .map(s -> s.substring(2))
            .limit(3)
            .toList();
        System.out.println(titles);
    }
}
