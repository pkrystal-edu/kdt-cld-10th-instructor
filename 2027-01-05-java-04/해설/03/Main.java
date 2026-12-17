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
    @Override String preview() { return "사진을 보냈습니다."; }
}
