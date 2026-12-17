public class Main {
    public static void main(String[] args) {
        String choice = new java.util.Scanner(System.in).nextLine();
        switch (choice) {
            case "매장" -> System.out.println("머그잔");
            case "포장" -> System.out.println("테이크아웃 컵");
            default -> System.out.println("매장 또는 포장을 선택해 주세요.");
        }
    }
}
