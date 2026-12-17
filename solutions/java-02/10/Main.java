public class Main {
    public static void main(String[] args) {
        int[] temps = {8, 14, 12, 18};
        int best = 0, day = 0;
        for (int i = 1; i < temps.length; i++) {
            int delta = temps[i] - temps[i - 1];
            if (delta > best) {
                best = delta;
                day = i + 1;
            }
        }
        System.out.println(day == 0 ? "상승 없음" : day + "일째 " + best + "도");
    }
}
