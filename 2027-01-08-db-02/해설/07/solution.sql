SELECT COUNT(*) AS booking_count,COUNT(DISTINCT member_id) AS booker_count FROM bookings WHERE status='BOOKED' AND booked_on BETWEEN '2027-01-02' AND '2027-01-04';
