public class Main {
    public static void main(String[] args) {
        for (int fee : new int[]{-100, 3001}) {
            try { System.out.println(myShare(fee) + "원"); }
            catch (IllegalArgumentException e) {
                System.out.println("금액을 확인해 주세요.");
            }
        }
    }
    static int myShare(int fee) {
        // TODO 금액을 검사한 뒤 내가 낼 몫을 반환하세요.
        return 0;
    }
}
