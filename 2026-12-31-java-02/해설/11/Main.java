public class Main {
    public static void main(String[] args) {
        String[] songs = {"봄", "밤", "별"};
        for (int i = 0; i < songs.length / 2; i++) {
            int other = songs.length - 1 - i;
            String temp = songs[i];
            songs[i] = songs[other];
            songs[other] = temp;
        }
        System.out.println(java.util.Arrays.toString(songs));
    }
}
