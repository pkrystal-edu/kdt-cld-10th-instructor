import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        int bookingId = Integer.parseInt(args[0]);
        int memberId = Integer.parseInt(args[1]);
        int workshopId = Integer.parseInt(args[2]);

        try (var connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/cld10_workshop",
                     System.getenv("DB_USER"), System.getenv("DB_PASSWORD"))) {
            connection.setAutoCommit(false);
            try {
                // TODO: UPDATE가 0행이면 롤백하고 "잔여 좌석 없음"을 출력하세요.
                // TODO: 1행이면 예약을 추가한 뒤 커밋하고 "예약 저장 " + bookingId를 출력하세요.
                // 예약일은 2027-01-05를 사용하세요. 아래 throw를 구현 코드로 바꾸세요.
                throw new SQLException("좌석 차감과 예약 저장을 구현하세요.");
            } catch (SQLException error) {
                connection.rollback();
                throw error;
            }
        } catch (SQLException error) {
            System.err.printf("SQLState %s / MySQL %d%n", error.getSQLState(), error.getErrorCode());
            System.exit(1);
        }
    }
}
