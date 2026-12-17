SELECT status,COUNT(*) AS booking_count FROM bookings GROUP BY status ORDER BY status;
