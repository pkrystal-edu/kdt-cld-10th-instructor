import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        var groceries = new ArrayList<String>();
        groceries.add("우유");
        groceries.add("식빵");
        groceries.add("우유");
        System.out.println(groceries.get(0));
        // TODO 목록의 실제 크기를 출력하세요.
    }
}
