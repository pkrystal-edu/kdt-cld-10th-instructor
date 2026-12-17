public class Main {
    public static void main(String[] args) {
        Volume volume = new Volume();
        System.out.println(volume.get());
        for (int next : new int[]{8, 12, 0, -1, 10}) {
            volume.set(next);
            System.out.println(volume.get());
        }
    }
}
class Volume {
    private int level = 5;
    void set(int next) {
        if (next >= 0 && next <= 10) level = next;
    }
    int get() { return level; }
}
