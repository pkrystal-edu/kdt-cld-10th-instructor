public class Main {
    public static void main(String[] args) {
        System.out.println(countRainDays(new int[]{20, 60, 80, 40}, 60));
        System.out.println(countRainDays(new int[]{}, 60));
    }
    static int countRainDays(int[] chances, int limit) {
        int days = 0;
        for (int chance : chances) {
            if (chance >= limit) days++;
        }
        return days;
    }
}
