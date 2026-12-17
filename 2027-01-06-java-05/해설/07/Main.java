public class Main {
    static int attempts, failures = 1;
    static void download() throws java.io.IOException {
        if (++attempts <= failures) throw new java.io.IOException();
    }
    public static void main(String[] args) {
        for (int i = 0; i < 2; i++) {
            try { download(); System.out.println("완료"); break; }
            catch (java.io.IOException e) {
                if (i == 1) System.out.println("나중에 다시 시도");
            }
        }
        System.out.println(attempts + "회");
    }
}
