public class Main {
    public static void main(String[] args) {
        int[] off = {0, 1, 3, 0};
        int[] on = {3, 2, 0, 3};
        if (on.length == 0) {
            System.out.println("운행 없음");
            return;
        }
        long aboard = 0, peak = 0;
        for (int i = 0; i < on.length; i++) {
            aboard = aboard - off[i] + on[i];
            peak = Math.max(peak, aboard);
        }
        aboard = 0;
        for (int i = 0; i < on.length; i++) {
            aboard = aboard - off[i] + on[i];
            if (aboard == peak) {
                System.out.println((i + 1) + "번 정류장 " + peak + "명");
            }
        }
    }
}
