class Ticket {
    // TODO
}
public class Main {
    public static void main(String[] args) {
        Ticket a = new Ticket(), b = new Ticket();
        System.out.println(a.number() + ", " + b.number());
        System.out.println(Ticket.issued() + "장");
        a.giveBack();
        a.giveBack();
        Ticket c = new Ticket();
        System.out.println(c.number() + "번 / 유효 " + Ticket.activeCount() + "장");
    }
}
