public class Main {
    public static void main(String[] args) {
        Message message = new PhotoMessage();
        System.out.println(message.preview());
    }
}
class Message {
    String preview() { return "새 메시지"; }
}
class PhotoMessage extends Message {
    // TODO 사진 메시지의 미리보기를 재정의하세요.
}
