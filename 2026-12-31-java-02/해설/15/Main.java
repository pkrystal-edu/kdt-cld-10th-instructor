public class Main {
    public static void main(String[] args) {
        int[] mb = {6, 2, 0, 1, 2, 4};
        int budget = 5;
        int left = 0, best = 0, length = 0;
        long sum = 0;
        for (int right = 0; right < mb.length; right++) {
            sum += mb[right];
            while (sum > budget) sum -= mb[left++];
            if (right - left + 1 > length) {
                best = left;
                length = right - left + 1;
            }
        }
        System.out.println(length == 0 ? "없음" : (best + 1) + "~" + (best + length));
    }
}
