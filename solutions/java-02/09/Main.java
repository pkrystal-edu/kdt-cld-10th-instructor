public class Main {
    public static void main(String[] args) {
        int played = 4;
        played = nextCount(played);
        played = nextCount(played);
        System.out.println(played);
    }
    static int nextCount(int played) {
        return played + 1;
    }
}
