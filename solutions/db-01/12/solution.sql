SELECT booking_id,DATE_FORMAT(booked_on,'%m/%d') AS display_date FROM bookings WHERE booked_on='2027-01-03' ORDER BY booking_id;
