public class Main {
    static int hour, start = -1;
    static void emit(int a, int b) {
        System.out.println(a + "~" + b);
    }
    static void accept(int[] batch) {
        for (int rain : batch) {
            if (rain >= 60 && start < 0) start = hour;
            if (rain < 60) finish();
            hour++;
        }
    }
    static void finish() {
        if (start >= 0) emit(start, hour - 1);
        start = -1;
    }
    public static void main(String[] args) {
        accept(new int[]{20, 60, 85});
        accept(new int[]{});
        accept(new int[]{70, 20, 60});
        finish();
    }
}
