SELECT w.workshop_id,COUNT(b.booking_id) AS booking_count FROM workshops w LEFT JOIN bookings b ON b.workshop_id=w.workshop_id AND b.status='BOOKED' GROUP BY w.workshop_id ORDER BY w.workshop_id;
