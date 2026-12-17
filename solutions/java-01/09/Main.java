public class Main {
    public static void main(String[] args) {
        var input = new java.util.Scanner(System.in);
        int price = input.nextInt();
        boolean tumbler = input.nextBoolean();
        int due = price;
        if (tumbler) due -= 300;
        if (due < 0) due = 0;
        System.out.println(due + "원");
    }
}
