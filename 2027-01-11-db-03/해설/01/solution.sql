START TRANSACTION;
INSERT INTO practice_notes VALUES(901,'재료 확인');
SELECT message FROM practice_notes WHERE note_id=901;
UPDATE practice_notes SET message='재료 확인 완료' WHERE note_id=901;
SELECT message FROM practice_notes WHERE note_id=901;
DELETE FROM practice_notes WHERE note_id=901;
SELECT COUNT(*) FROM practice_notes WHERE note_id=901;
ROLLBACK;
