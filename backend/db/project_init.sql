CREATE DATABASE IF NOT EXISTS lion_wallet;

CREATE USER IF NOT EXISTS 'project1'@'localhost' IDENTIFIED WITH caching_sha2_password BY 'password';
GRANT CREATE, ALTER, DROP, INSERT, UPDATE, DELETE, SELECT, REFERENCES, RELOAD on *.* TO 'project1'@'localhost
' WITH GRANT OPTION;
FLUSH PRIVILEGES;

USE lion_wallet;

CREATE TABLE IF NOT EXISTS users (
	id BIGINT PRIMARY KEY AUTO_INCREMENT,
	username VARCHAR(32) UNIQUE NOT NULL,
	password VARCHAR(255) NOT NULL,
	nickname VARCHAR(32) NOT NULL,
	created_at DATETIME NOT NULL,
	updated_at DATETIME NOT NULL,
	deleted_at DATETIME );

CREATE TABLE IF NOT EXISTS payments (
	id BIGINT AUTO_INCREMENT,
	category ENUM('FIXED','FOOD','HOBBY','TRANSPORT','MISC') NOT NULL,
	title VARCHAR(32), amount BIGINT NOT NULL,
	user_id BIGINT NOT NULL,
	spent_date DATETIME NOT NULL,
	created_at DATETIME NOT NULL,
	updated_at DATETIME NOT NULL,
	deleted_at DATETIME,
	PRIMARY KEY (id),
	FOREIGN KEY (user_id) REFERENCES users(id));

INSERT IGNORE INTO users (username, password, nickname, created_at, updated_at) VALUES("marlow58", "wwwmarlow58kr",
"marlow58", STR_TO_DATE('17-12-2020','%d-%m-%Y'), STR_TO_DATE('17-12-2020','%d-%m-%Y'));

SELECT * FROM users;

INSERT INTO payments (category, title, user_id, amount, spent_date, created_at, updated_at) VALUES('HOBBY', "
회중시계 직구", 1, 115000, STR_TO_DATE('17-12-2022','%d-%m-%Y'), STR_TO_DATE('17-12-2022','%d-%m-%Y'), STR_TO_DATE('17-12-2022','%d-%m-%Y'));

INSERT INTO payments (category, title, user_id, amount, spent_date, created_at, updated_at) VALUES('MISC', "
치과 진료", 1, 120000, STR_TO_DATE('19-12-2022','%d-%m-%Y'), STR_TO_DATE('19-12-2022','%d-%m-%Y'), STR_TO_DATE('20-12-2022','%d-%m-%Y'));

INSERT INTO payments (category, title, user_id, amount, spent_date, created_at, updated_at) VALUES('HOBBY', "
숙소 예약", 1, 220000, STR_TO_DATE('24-12-2022','%d-%m-%Y'), STR_TO_DATE('24-12-2022','%d-%m-%Y'), STR_TO_DATE('24-12-2022','%d-%m-%Y'));

INSERT INTO payments (category, title, user_id, amount, spent_date, created_at, updated_at) VALUES('FOOD', "
카페 방문", 1, 12000, STR_TO_DATE('25-12-2022','%d-%m-%Y'), STR_TO_DATE('25-12-2022','%d-%m-%Y'), STR_TO_DATE('25-12-2022','%d-%m-%Y'));

SELECT * FROM payments;
