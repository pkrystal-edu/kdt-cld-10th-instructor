public class Main {
    static java.util.Optional<String> firstMilk(java.util.List<String> items) {
        return items.stream().filter(s -> s.contains("우유")).findFirst();
    }
    public static void main(String[] args) {
        var found = firstMilk(java.util.List.of("식빵", "저지방 우유", "딸기 우유"));
        var empty = firstMilk(java.util.List.of("달걀"));
        // TODO 첫 상품명, 없을 때의 안내, 빈 결과 여부를 출력하세요.
    }
}
