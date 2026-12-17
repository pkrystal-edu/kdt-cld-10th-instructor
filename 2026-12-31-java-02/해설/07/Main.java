public class Main {
    public static void main(String[] args) {
        boolean[] used = {true, false, false};
        int free = -1;
        for (int i = 0; i < used.length; i++) {
            if (!used[i]) { free = i + 1; break; }
        }
        System.out.println(free < 0 ? "만석" : free + "번");
    }
}
