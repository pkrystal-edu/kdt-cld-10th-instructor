import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        var groceries = new ArrayList<String>();
        groceries.add("우유");
        groceries.add("식빵");
        groceries.add("우유");
        System.out.println(groceries.get(0));
        System.out.println(groceries.size() + "개");
    }
}
