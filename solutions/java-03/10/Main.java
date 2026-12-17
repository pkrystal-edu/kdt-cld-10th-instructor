class Memo {
    private String item;
    Memo(String item) { this.item = item; }
    void edit(String s) { item = s; }
    String read() { return item; }
    Memo copy() { return new Memo(item); }
}
public class Main {
    public static void main(String[] args) {
        Memo a = new Memo("우유"), b = a.copy();
        b.edit("사과");
        System.out.println(a.read() + " / " + b.read());
    }
}
