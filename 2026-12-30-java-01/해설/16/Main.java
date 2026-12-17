public class Main {
    public static void main(String[] args) {
        int off = 1430, on = 15;
        int previousTransfers = 2;
        int gap = on - off;
        if (gap < 0) gap += 1440;
        System.out.println(gap <= 30 && previousTransfers < 2 ? "환승" : "일반");
        System.out.println(gap + "분");
    }
}
