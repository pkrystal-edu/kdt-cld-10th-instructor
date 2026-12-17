public class Main {
    static int hour, start = -1;
    static void emit(int a, int b) {
        System.out.println(a + "~" + b);
    }
    static void accept(int[] batch) {
        int first = -1;
        for (int rain : batch) {
            if (rain >= 60 && first < 0) first = hour;
            if (rain < 60 && first >= 0) {
                emit(first, hour - 1);
                first = -1;
            }
            hour++;
        }
        if (first >= 0) emit(first, hour - 1);
    }
    static void finish() {
        // TODO 마지막 구간은 여기서 한 번만 확정하세요.
    }
    public static void main(String[] args) {
        accept(new int[]{20, 60, 85});
        accept(new int[]{});
        accept(new int[]{70, 20, 60});
        finish();
    }
}
