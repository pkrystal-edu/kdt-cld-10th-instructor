CREATE TABLE IF NOT EXISTS practice_attendance (booking_id INT PRIMARY KEY, attended TINYINT NOT NULL CHECK(attended IN (0,1)), FOREIGN KEY(booking_id) REFERENCES bookings(booking_id)) ENGINE=InnoDB;
START TRANSACTION;
INSERT INTO practice_attendance VALUES(101,1);
-- 아래 문은 별도로 실행: FK 오류가 나야 합니다.
-- INSERT INTO practice_attendance VALUES(999,1);
ROLLBACK;
SELECT COUNT(*) FROM practice_attendance;
