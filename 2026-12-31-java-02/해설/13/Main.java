public class Main {
    public static void main(String[] args) {
        int n = 5;
        int[] labels = {4, 1, 5, 2};
        int missing = 0;
        for (int id = 1; id <= n; id++) missing += id;
        for (int id : labels) missing -= id;
        System.out.println(missing + "번");
    }
}
