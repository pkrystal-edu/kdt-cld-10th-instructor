public class Main {
    public static void main(String[] args) {
        FocusTimer timer = new FocusTimer(0);
        System.out.println(timer.minutes() + "분");
        timer.set(60);
        timer.set(61);
        System.out.println(timer.minutes() + "분");
    }
}
class FocusTimer {
    private int minutes = 25;
    FocusTimer(int requested) { set(requested); }
    void set(int requested) {
        if (requested >= 1 && requested <= 60) minutes = requested;
    }
    int minutes() { return minutes; }
}
