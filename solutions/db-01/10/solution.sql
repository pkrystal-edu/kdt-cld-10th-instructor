SELECT workshop_id,seats_left,CASE WHEN seats_left=0 THEN '마감' WHEN seats_left=1 THEN '마감 임박' ELSE '예약 가능' END AS availability FROM workshops ORDER BY workshop_id;
