public class Main {
    public static void main(String[] args) {
        int[] prices = {1800, 2500, 0, 900};
        long total = 0;
        int i = 0;
        while (i < prices.length) {
            int price = prices[i++];
            if (price == 0) break;
            total += price;
        }
        System.out.println(total + "원");
    }
}
