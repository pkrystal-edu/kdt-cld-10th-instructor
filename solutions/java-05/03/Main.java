public class Main {
    public static void main(String[] args) {
        String[] notes = {"2000000000", "나중에 확인", "500000000"};
        long sum = 0;
        int missing = 0;
        for (String note : notes) {
            try { sum += Integer.parseInt(note); }
            catch (NumberFormatException e) { missing++; }
        }
        System.out.println("합계 " + sum + "원");
        System.out.println("확인 필요 " + missing + "건");
    }
}
