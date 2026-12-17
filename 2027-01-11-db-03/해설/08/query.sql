UPDATE workshops SET seats_left=seats_left-1 WHERE workshop_id=? AND seats_left>0;
INSERT INTO bookings(booking_id,member_id,workshop_id,booked_on) VALUES(?,?,?,?);
-- 같은 연결; UPDATE 행 수 0 → rollback; 두 문 성공 → commit; SQLException → rollback.
