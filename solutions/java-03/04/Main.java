public class Main {
    public static void main(String[] args) {
        Alarm alarm = new Alarm("출근", "07:30");
        System.out.println(alarm.label());
    }
}
class Alarm {
    String name, time;
    Alarm(String name, String time) {
        this.name = name;
        this.time = time;
    }
    String label() { return time + " " + name; }
}
