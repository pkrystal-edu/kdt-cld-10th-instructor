public class Main {
    public static void main(String[] args) {
        Photo first = new Photo();
        Photo second = new Photo();
        System.out.println(first.number + "번 사진");
        System.out.println(second.number + "번 사진");
    }
}
class Photo {
    private static int count;
    final int number;
    Photo() { number = ++count; }
}
