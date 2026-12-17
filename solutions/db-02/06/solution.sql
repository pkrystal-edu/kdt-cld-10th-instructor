SELECT m.member_id,m.display_name FROM members m LEFT JOIN bookings b ON b.member_id=m.member_id AND b.status='BOOKED' WHERE b.booking_id IS NULL ORDER BY m.member_id;
