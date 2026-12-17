public class Main {
    static long refund(int paid, int units, int before, int count) {
        if (count <= 0 || count > units - before) return -1;
        long past = (long) paid * before / units;
        long next = (long) paid * (before + count) / units;
        return next - past;
    }
    static void print(long value) {
        System.out.println(value < 0 ? "거절" : value + "원");
    }
    public static void main(String[] args) {
        print(refund(1000, 3, 0, 1));
        print(refund(1000, 3, 1, 2));
        print(refund(1000, 3, 2, 2));
    }
}
