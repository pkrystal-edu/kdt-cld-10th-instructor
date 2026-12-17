public class Main {
    static int attempts, failures = 1;
    static void download() throws java.io.IOException {
        if (++attempts <= failures) throw new java.io.IOException();
    }
    public static void main(String[] args) {
        // TODO
        System.out.println(attempts + "회");
    }
}
