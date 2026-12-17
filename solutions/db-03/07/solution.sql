-- A와 B에서 각각 실행해 연결 ID 확인
SELECT CONNECTION_ID();
-- A
START TRANSACTION;
SELECT seats_left FROM workshops WHERE workshop_id=10 FOR UPDATE;
-- B (A가 잠금을 가진 동안)
SET SESSION innodb_lock_wait_timeout=3;
START TRANSACTION;
SELECT seats_left FROM workshops WHERE workshop_id=10 FOR UPDATE;
ROLLBACK;
-- A
ROLLBACK;
-- B 재시도
START TRANSACTION;
SELECT seats_left FROM workshops WHERE workshop_id=10 FOR UPDATE;
ROLLBACK;
