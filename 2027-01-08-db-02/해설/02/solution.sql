SELECT b.booking_id,m.display_name,w.title FROM bookings b JOIN members m ON m.member_id=b.member_id JOIN workshops w ON w.workshop_id=b.workshop_id WHERE b.status='CANCELLED' ORDER BY b.booking_id;
