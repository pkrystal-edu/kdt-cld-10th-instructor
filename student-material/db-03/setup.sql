-- CLD10 보조 실습 · 합성 데이터. 개인 로컬 MySQL에서만 실행하세요.
CREATE DATABASE IF NOT EXISTS cld10_workshop CHARACTER SET utf8mb4;
USE cld10_workshop;

CREATE TABLE IF NOT EXISTS members (
  member_id INT PRIMARY KEY, display_name VARCHAR(30) NOT NULL,
  tier VARCHAR(12) NOT NULL, email VARCHAR(100) UNIQUE
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS workshops (
  workshop_id INT PRIMARY KEY, title VARCHAR(60) NOT NULL,
  fee INT NOT NULL, seats_left INT NOT NULL,
  CONSTRAINT chk_fee CHECK (fee >= 0),
  CONSTRAINT chk_seats CHECK (seats_left >= 0)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS bookings (
  booking_id INT PRIMARY KEY, member_id INT NOT NULL, workshop_id INT NOT NULL,
  booked_on DATE NOT NULL, status VARCHAR(12) NOT NULL DEFAULT 'BOOKED',
  CONSTRAINT fk_booking_member FOREIGN KEY (member_id) REFERENCES members(member_id),
  CONSTRAINT fk_booking_workshop FOREIGN KEY (workshop_id) REFERENCES workshops(workshop_id),
  CONSTRAINT chk_booking_status CHECK (status IN ('BOOKED', 'CANCELLED'))
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS practice_notes (
  note_id INT PRIMARY KEY, message VARCHAR(100) NOT NULL
) ENGINE=InnoDB;

-- 이미 같은 번호에 기록이 있으면 변경하지 않습니다. 초기값 검산은 새 스키마 또는 실습 기록 정리 뒤에 하세요.
INSERT INTO members VALUES
  (1,'하루','BASIC','haru@example.invalid'), (2,'유리','PLUS',NULL),
  (3,'모아','BASIC','moa@example.invalid'), (4,'온유','PLUS',NULL)
ON DUPLICATE KEY UPDATE member_id=members.member_id;
INSERT INTO workshops VALUES
  (10,'도자기',18000,2),(20,'가죽 공예',25000,0),
  (30,'수채화',18000,3),(40,'자수',14000,1)
ON DUPLICATE KEY UPDATE workshop_id=workshops.workshop_id;
INSERT INTO bookings VALUES
  (101,1,10,'2027-01-02','BOOKED'),(102,2,10,'2027-01-02','BOOKED'),
  (103,1,20,'2027-01-03','CANCELLED'),(104,2,30,'2027-01-03','BOOKED'),
  (105,3,20,'2027-01-04','BOOKED'),(106,3,30,'2027-01-04','CANCELLED')
ON DUPLICATE KEY UPDATE booking_id=bookings.booking_id;
