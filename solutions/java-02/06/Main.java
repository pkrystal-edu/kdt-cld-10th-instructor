public class Main {
    public static void main(String[] args) {
        int[] temps = {12, 15, 15, 11, 14};
        int warmer = 0;
        for (int i = 1; i < temps.length; i++) {
            if (temps[i] > temps[i - 1]) warmer++;
        }
        System.out.println(warmer + "일");
    }
}
