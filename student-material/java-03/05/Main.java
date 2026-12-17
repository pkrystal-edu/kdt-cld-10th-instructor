public class Main {
    public static void main(String[] args) throws Exception {
        Volume volume = new Volume();
        System.out.println(volume.get());
        for (int next : new int[]{8, 12, 0, -1, 10}) {
            volume.set(next);
            System.out.println(volume.get());
        }
    }
}
