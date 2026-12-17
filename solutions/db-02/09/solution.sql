START TRANSACTION;
INSERT INTO practice_attendance(booking_id,attended) VALUES (102,2); -- CHECK 오류가 예상됨
ROLLBACK;
SELECT COUNT(*) FROM practice_attendance WHERE booking_id=102;
