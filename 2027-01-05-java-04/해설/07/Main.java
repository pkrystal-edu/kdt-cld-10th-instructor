public class Main {
    public static void main(String[] args) {
        Setting<String> nickname = new Setting<>("하늘");
        Setting<Integer> size = new Setting<>(16);
        System.out.println(nickname.get() + " / " + (size.get() + 2));
    }
}
class Setting<T> {
    private final T value;
    Setting(T value) { this.value = value; }
    T get() { return value; }
}
