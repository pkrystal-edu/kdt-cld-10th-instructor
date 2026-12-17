SELECT b.booking_id,m.display_name,w.title FROM bookings b JOIN members m ON b.member_id=m.member_id JOIN workshops w ON b.workshop_id=w.workshop_id WHERE b.status='BOOKED' ORDER BY b.booking_id;
