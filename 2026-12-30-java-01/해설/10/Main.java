public class Main {
    public static void main(String[] args) {
        int eggs = 14;
        int boxes = (eggs + 5) / 6;
        int empty = boxes * 6 - eggs;
        System.out.println(boxes + "상자 / 빈칸 " + empty + "개");
    }
}
