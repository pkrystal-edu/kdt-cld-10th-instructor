public class Main {
    public static void main(String[] args) {
        int points = new java.util.Scanner(System.in).nextInt();
        if (points >= 10) System.out.println("무료 음료를 고르세요.");
        else System.out.println((10 - points) + "포인트 더 모아 주세요.");
    }
}
