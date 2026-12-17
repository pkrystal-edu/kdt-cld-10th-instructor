import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) throws Exception {
        int memberId = Integer.parseInt(args[0]);
        String url = "jdbc:mysql://localhost:3306/cld10_workshop";
        try (var conn = DriverManager.getConnection(url, System.getenv("DB_USER"), System.getenv("DB_PASSWORD"))) {
            // TODO: BOOKED 상태인 예약 번호를 조회할 PreparedStatement를 준비하세요.
            // TODO: 회원 번호를 바인딩하고 결과를 한 줄에 하나씩 출력하세요.
        }
    }
}
