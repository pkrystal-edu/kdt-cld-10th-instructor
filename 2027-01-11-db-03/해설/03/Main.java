import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) throws Exception {
        int memberId = Integer.parseInt(args[0]);
        String sql = """
            SELECT booking_id FROM bookings
            WHERE member_id = ? AND status = 'BOOKED'
            ORDER BY booking_id
            """;

        try (var connection = DriverManager.getConnection(System.getenv("CLD10_DB_URL"),
                     System.getenv("DB_USER"), System.getenv("DB_PASSWORD"));
             var statement = connection.prepareStatement(sql)) {
            statement.setInt(1, memberId);
            try (var rows = statement.executeQuery()) {
                while (rows.next()) {
                    System.out.println(rows.getInt("booking_id"));
                }
            }
        }
    }
}
