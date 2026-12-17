class Memo {
    // TODO
}
public class Main {
    public static void main(String[] args) {
        Memo a = new Memo("우유"), b = a.copy();
        b.edit("사과");
        System.out.println(a.read() + " / " + b.read());
    }
}
