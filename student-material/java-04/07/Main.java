public class Main {
    public static void main(String[] args) {
        Setting<String> nickname = new Setting<>("하늘");
        Setting<Integer> size = new Setting<>(16);
        System.out.println(nickname.get() + " / " + (size.get() + 2));
    }
}
class Setting<T> {
    // TODO 값을 저장할 필드와 생성자, get()을 작성하세요.
}
