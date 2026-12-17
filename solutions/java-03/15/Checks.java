public class Checks {
    static void same(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("기대 " + expected + " / 실제 " + actual);
        }
    }
    public static void main(String[] args) {
        Alarm a = new Alarm(7,1438), b = new Alarm(8,1438);
        a.snooze();
        same(3, a.minute()); same(1438, b.minute());
        same(false,a.deliver(8,1)); same(false,a.deliver(7,0));
        same(true,a.deliver(7,1)); same(false,a.deliver(7,1));
        same(true,b.deliver(8,0)); a.snooze(); same(true,a.deliver(7,2));
        Alarm delayed = new Alarm(9, 0);
        delayed.snooze();
        same(true, delayed.deliver(9, 1));
        same(false, delayed.deliver(9, 0));
        same(false, delayed.deliver(9, 1));
        System.out.println("검사 통과");
    }
}
