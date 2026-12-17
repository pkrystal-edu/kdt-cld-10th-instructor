public class Main {
    public static void main(String[] args) throws Exception {
        for (Mode mode : Mode.values()) {
            System.out.println(caption(mode));
        }
    }
}
