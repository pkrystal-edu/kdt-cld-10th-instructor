EXPLAIN SELECT booking_id FROM bookings WHERE booked_on='2027-01-02' AND status='BOOKED';
CREATE INDEX idx_practice_booked_status ON bookings(booked_on,status);
EXPLAIN SELECT booking_id FROM bookings WHERE booked_on='2027-01-02' AND status='BOOKED';
DROP INDEX idx_practice_booked_status ON bookings;
