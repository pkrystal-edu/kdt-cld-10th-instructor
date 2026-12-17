public class Main {
    public static void main(String[] args) throws Exception {
        FocusTimer timer = new FocusTimer(0);
        System.out.println(timer.minutes() + "분");
        timer.set(60);
        timer.set(61);
        System.out.println(timer.minutes() + "분");
    }
}
