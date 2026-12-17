public class Main {
    public static void main(String[] args) {
        System.out.println(photoName(new Photo("바다.jpg")));
        System.out.println(photoName(null));
    }
    static String photoName(Photo photo) {
        if (photo == null) return "기본 이미지";
        return photo.file;
    }
}
class Photo {
    String file;
    Photo(String file) { this.file = file; }
}
