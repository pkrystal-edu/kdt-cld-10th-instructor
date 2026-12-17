CREATE OR REPLACE VIEW v_workshop_active_bookings AS SELECT booking_id,member_id,workshop_id FROM bookings WHERE status='BOOKED';
SELECT booking_id FROM v_workshop_active_bookings WHERE member_id=2 ORDER BY booking_id;
