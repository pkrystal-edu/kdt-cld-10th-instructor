public class Main {
    public static void main(String[] args) {
        int hour = 23, minute = 40, cycle = 45;
        int end = hour * 60 + minute + cycle;
        String day = end >= 1440 ? "내일" : "오늘";
        int clock = end % 1440;
        System.out.printf("%s %02d:%02d%n", day, clock / 60, clock % 60);
    }
}
