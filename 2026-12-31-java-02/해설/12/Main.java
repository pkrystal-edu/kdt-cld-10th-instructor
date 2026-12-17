public class Main {
    public static void main(String[] args) {
        System.out.println(bestTriple("4443888"));
        System.out.println(bestTriple("000"));
        System.out.println(bestTriple("120"));
        System.out.println(bestTriple(""));
        System.out.println(bestTriple("11"));
    }
    static int bestTriple(String text) {
        int best = -1;
        for (int i = 2; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == text.charAt(i-1) && c == text.charAt(i-2)) {
                best = Math.max(best, 111 * (c - '0'));
            }
        }
        return best;
    }
}
