public class Main {
    public static void main(String[] args) {
        int width = 15, height = 10;
        int paperW = 10, paperH = 15;
        if (width <= paperW && height <= paperH) System.out.println("그대로");
        else if (height <= paperW && width <= paperH) System.out.println("회전");
        else System.out.println("다른 용지");
    }
}
