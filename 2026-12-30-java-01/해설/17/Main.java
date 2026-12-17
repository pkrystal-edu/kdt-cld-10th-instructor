public class Main {
    public static void main(String[] args) {
        var input = new java.util.Scanner(System.in);
        int start = input.nextInt(), stay = input.nextInt();
        int night = input.nextInt(), span = input.nextInt();
        int from = (start - night + 1440) % 1440;
        int end = from + stay;
        int today = Math.max(0, Math.min(end, span) - from);
        int tomorrow = Math.max(0, Math.min(end, 1440 + span) - 1440);
        System.out.println((today + tomorrow) + "분");
    }
}
