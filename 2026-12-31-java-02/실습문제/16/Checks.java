public class Checks {
    static void same(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("기대 " + expected + " / 실제 " + actual);
        }
    }
    static String forecast(int[][] batches) {
        var original = System.out;
        var buffer = new java.io.ByteArrayOutputStream();
        Main.hour = 0;
        Main.start = -1;
        try {
            System.setOut(new java.io.PrintStream(buffer, true, java.nio.charset.StandardCharsets.UTF_8));
            for (int[] batch : batches) Main.accept(batch);
            Main.finish();
            Main.finish();
        } finally {
            System.setOut(original);
        }
        return buffer.toString(java.nio.charset.StandardCharsets.UTF_8).replace("\r\n", "\n");
    }
    public static void main(String[] args) {
        same("1~3\n5~5\n", forecast(new int[][]{{20,60,85},{},{70,20,60}}));
        same(forecast(new int[][]{{60,80,20}}), forecast(new int[][]{{60},{},{80,20}}));
        same("", forecast(new int[][]{{},{20,59}}));
        // TODO 문제에서 요청한 반례를 한 가지 추가하세요.
        System.out.println("검사 통과");
    }
}
