CREATE DATABASE IF NOT EXISTS campus_booking DEFAULT CHARSET utf8mb4;
USE campus_booking;

CREATE TABLE shop (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL COMMENT '商家名称',
    intro VARCHAR(255) COMMENT '介绍',
    time VARCHAR(100) COMMENT '营业时间',
    max_count INT DEFAULT 10 COMMENT '每日最大预约数'
);

CREATE TABLE `order` (
    id INT PRIMARY KEY AUTO_INCREMENT,
    shop_id INT NOT NULL,
    username VARCHAR(30) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    book_date VARCHAR(30) NOT NULL,
    status VARCHAR(20) DEFAULT '待确认',
    create_time DATETIME DEFAULT NOW()
);

INSERT INTO shop(name, intro, time, max_count) VALUES 
('校园打印店','打印复印','9:00-22:00',20),
('校园咖啡店','咖啡饮品','10:00-23:00',15);