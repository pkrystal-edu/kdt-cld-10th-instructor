public class Main {
    public static void main(String[] args) {
        int[] steps = {3200, -1, 0, 4100};
        int days = 0;
        long sum = 0;
        for (int count : steps) {
            if (count == -1) continue;
            days++;
            sum += count;
        }
        System.out.println(days + "일 / " + sum + "걸음");
    }
}
