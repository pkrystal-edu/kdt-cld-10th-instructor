public class Main {
    public static void main(String[] args) {
        int clipA = 1_500_000_000, clipB = 1_500_000_000;
        long late = clipA + clipB;
        long total = (long) clipA + clipB;
        System.out.println(late);
        System.out.println(total);
    }
}
