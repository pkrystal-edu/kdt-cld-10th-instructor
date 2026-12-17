public class Main {
    public static void main(String[] args) {
        int[] books = {2, 3, 4, 1};
        int limit = 5;
        int count = 0, weight = 0;
        for (int book : books) {
            if (book > limit - weight) break;
            weight += book;
            count++;
        }
        System.out.println(count + "권 " + weight + "kg");
    }
}
