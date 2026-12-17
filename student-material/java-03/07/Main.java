class Bookmark {
    // TODO
}
public class Main {
    public static void main(String[] args) {
        Bookmark book = new Bookmark();
        book.save(18); book.save(0);
        System.out.println(book.page());
    }
}
