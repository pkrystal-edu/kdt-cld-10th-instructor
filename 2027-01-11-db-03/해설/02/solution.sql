START TRANSACTION;
UPDATE workshops SET seats_left=seats_left-1 WHERE workshop_id=10 AND seats_left>0;
SELECT ROW_COUNT();
-- 결과가 1일 때만 다음 문을 실행
INSERT INTO bookings(booking_id,member_id,workshop_id,booked_on) VALUES(901,4,10,'2027-01-05');
SELECT seats_left FROM workshops WHERE workshop_id=10;
SELECT COUNT(*) FROM bookings WHERE booking_id=901;
ROLLBACK;
SELECT seats_left FROM workshops WHERE workshop_id=10;
SELECT COUNT(*) FROM bookings WHERE booking_id=901;
