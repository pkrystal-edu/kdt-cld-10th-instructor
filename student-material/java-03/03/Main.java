public class Main {
    public static void main(String[] args) {
        System.out.println(photoName(new Photo("바다.jpg")));
        System.out.println(photoName(null));
    }
    static String photoName(Photo photo) {
        // TODO 사진의 유무에 따라 표시할 이름을 반환하세요.
        return "";
    }
}
class Photo {
    String file;
    Photo(String file) { this.file = file; }
}
