class Alarm {
    private final int id;
    private int minute, version;
    Alarm(int id, int minute) { this.id = id; this.minute = minute; }
    int minute() { return minute; }
    private boolean rang;
    void snooze() {
        minute = (minute + 5) % 1440;
        version++;
        rang = false;
    }
    boolean deliver(int target, int ticket) {
        if (target != id || ticket != version || rang) return false;
        rang = true;
        return true;
    }
}
public class Main {
    public static void main(String[] args) {
        Alarm a = new Alarm(7, 1438);
        a.snooze();
        System.out.println(a.minute() + "분");
        System.out.println(a.deliver(7, 0));
        System.out.println(a.deliver(7, 1));
        System.out.println(a.deliver(7, 1));
    }
}
