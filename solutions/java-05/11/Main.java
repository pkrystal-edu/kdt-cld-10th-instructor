public class Main {
    public static void main(String[] args) {
        var titles = java.util.List.of("  저녁 산책 ", "산책 일기", "여름");
        String query = "산책";
        String result = titles.stream()
            .map(String::trim)
            .filter(s -> s.contains(query))
            .findFirst().orElse("검색 결과 없음");
        System.out.println(result);
    }
}
