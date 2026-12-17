import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        int bookingId = Integer.parseInt(args[0]);
        int memberId = Integer.parseInt(args[1]);
        int workshopId = Integer.parseInt(args[2]);

        try (var connection = DriverManager.getConnection(System.getenv("CLD10_DB_URL"),
                     System.getenv("DB_USER"), System.getenv("DB_PASSWORD"))) {
            boolean booked = reserve(connection, bookingId, memberId, workshopId);
            System.out.println(booked ? "예약 저장 " + bookingId : "잔여 좌석 없음");
        } catch (SQLException error) {
            System.err.printf("SQLState %s / MySQL %d%n", error.getSQLState(), error.getErrorCode());
            for (Throwable rollbackError : error.getSuppressed()) {
                System.err.println("롤백 오류: " + rollbackError.getMessage());
            }
            System.exit(1);
        }
    }

    private static boolean reserve(Connection connection, int bookingId, int memberId, int workshopId)
            throws SQLException {
        connection.setAutoCommit(false);
        String update = """
            UPDATE workshops SET seats_left = seats_left - 1
            WHERE workshop_id = ? AND seats_left > 0
            """;
        String insert = """
            INSERT INTO bookings (booking_id, member_id, workshop_id, booked_on)
            VALUES (?, ?, ?, ?)
            """;

        try (var seat = connection.prepareStatement(update);
             var booking = connection.prepareStatement(insert)) {
            seat.setInt(1, workshopId);
            if (seat.executeUpdate() == 0) {
                connection.rollback();
                return false;
            }

            booking.setInt(1, bookingId);
            booking.setInt(2, memberId);
            booking.setInt(3, workshopId);
            booking.setDate(4, Date.valueOf("2027-01-05"));
            booking.executeUpdate();
            connection.commit();
            return true;
        } catch (SQLException error) {
            try {
                connection.rollback();
            } catch (SQLException rollbackError) {
                error.addSuppressed(rollbackError);
            }
            throw error;
        }
    }
}
