SELECT booked_on,COUNT(*) AS booking_count FROM bookings WHERE status='BOOKED' AND booked_on BETWEEN '2027-01-02' AND '2027-01-04' GROUP BY booked_on ORDER BY booking_count DESC,booked_on;
