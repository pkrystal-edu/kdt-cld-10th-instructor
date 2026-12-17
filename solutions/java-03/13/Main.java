public class Main {
    public static void main(String[] args) {
        Alarm[] alarms = {new Alarm(41, "기상"), new Alarm(72, "기상")};
        enable(alarms, 72);
        enable(alarms, 99);
        for (Alarm alarm : alarms) System.out.println(alarm.label());
    }
    static void enable(Alarm[] alarms, int id) {
        for (Alarm alarm : alarms) {
            if (alarm.id == id) {
                alarm.on = true;
                return;
            }
        }
    }
}
class Alarm {
    final int id;
    final String name;
    boolean on;
    Alarm(int id, String name) { this.id = id; this.name = name; }
    String label() { return id + " " + name + (on ? " 켜짐" : " 꺼짐"); }
}
