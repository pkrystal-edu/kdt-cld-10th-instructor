SELECT COUNT(*) FROM practice_notes WHERE note_id=902;
START TRANSACTION;
INSERT INTO practice_notes VALUES (902,'롤백 연습');
SELECT COUNT(*) FROM practice_notes WHERE note_id=902;
ROLLBACK;
SELECT COUNT(*) FROM practice_notes WHERE note_id=902;
