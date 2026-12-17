public class Main {
    public static void main(String[] args) {
        int minPaid = 3000, junPaid = 9000;
        int share = (minPaid + junPaid) / 2;
        if (minPaid < share) System.out.println("민 → 준 " + (share - minPaid) + "원");
        else if (junPaid < share) System.out.println("준 → 민 " + (share - junPaid) + "원");
        else System.out.println("정산 완료");
    }
}
