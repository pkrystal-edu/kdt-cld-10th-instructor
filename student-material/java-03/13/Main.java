public class Main {
    public static void main(String[] args) throws Exception {
        Alarm[] alarms = {new Alarm(41, "기상"), new Alarm(72, "기상")};
        enable(alarms, 72);
        enable(alarms, 99);
        for (Alarm alarm : alarms) System.out.println(alarm.label());
    }
}
