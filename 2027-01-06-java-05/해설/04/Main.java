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
        if (fee < 0) throw new IllegalArgumentException();
        return fee / 2 + fee % 2;
    }
}
