import java.nio.file.*;
import java.io.IOException;
public class Main {
    public static void main(String[] args) {
        readList("groceries.txt");
        readList("no-list.txt");
        readList("bad-utf8.txt");
    }
    static void readList(String name) {
        try (var reader = Files.newBufferedReader(Path.of(name))) {
            int count = 0;
            while (reader.readLine() != null) count++;
            System.out.println("살 것 " + count + "개");
        } catch (NoSuchFileException e) {
            System.out.println("목록이 없어요.");
        } catch (IOException e) {
            System.out.println("목록을 읽을 수 없어요.");
        }
    }
}
