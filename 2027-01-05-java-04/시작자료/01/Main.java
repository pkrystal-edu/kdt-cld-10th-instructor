public class Main {
    public static void main(String[] args) {
        EBook book = new EBook();
        System.out.println(book.title());
    }
}
class Book {
    String title() { return "어린 왕자"; }
}
class EBook { } // TODO Book의 title()을 물려받으세요.
