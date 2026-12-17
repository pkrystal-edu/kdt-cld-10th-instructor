public class Main {
    public static void main(String[] args) {
        for (Mode mode : Mode.values()) {
            System.out.println(caption(mode));
        }
    }
    static String caption(Mode mode) {
        return switch (mode) {
            case RING -> "벨소리";
            case VIBRATE -> "진동";
            case SILENT -> "무음";
        };
    }
}
enum Mode { RING, VIBRATE, SILENT }
