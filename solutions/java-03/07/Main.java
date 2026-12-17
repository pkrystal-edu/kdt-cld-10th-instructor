class Bookmark {
    private int current = 1;
    void save(int p) { if (p >= 1) current = p; }
    int page() { return current; }
}
public class Main {
    public static void main(String[] args) {
        Bookmark book = new Bookmark();
        book.save(18); book.save(0);
        System.out.println(book.page());
    }
}
