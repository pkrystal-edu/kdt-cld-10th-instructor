START TRANSACTION;
UPDATE workshops SET seats_left=seats_left-1 WHERE workshop_id=20 AND seats_left>0;
SELECT ROW_COUNT();
SELECT seats_left FROM workshops WHERE workshop_id=20;
ROLLBACK;
