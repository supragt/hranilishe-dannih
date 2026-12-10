-- Полный скрипт для лаб 4 и 5: БД book
-- Создание, заполнение, индексы, обновления, запросы с JOIN и вложенные

DROP DATABASE IF EXISTS book;
CREATE DATABASE book CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE book;

CREATE TABLE catalogs (
    cat_ID INT(6) NOT NULL AUTO_INCREMENT,
    cat_name VARCHAR(30) NOT NULL,
    PRIMARY KEY (cat_ID)
) ENGINE=InnoDB;

CREATE TABLE books (
    book_ID INT(6) NOT NULL AUTO_INCREMENT,
    b_name VARCHAR(100) NOT NULL,
    b_author VARCHAR(100) NOT NULL,
    b_year YEAR NOT NULL,
    b_price DECIMAL(7,2) NULL DEFAULT '0.00',
    b_count INT(6) NULL DEFAULT '0',
    b_cat_ID INT(6) NOT NULL DEFAULT '0',
    PRIMARY KEY (book_ID),
    FOREIGN KEY (b_cat_ID) REFERENCES catalogs(cat_ID) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE users (
    user_ID INT(6) NOT NULL AUTO_INCREMENT,
    u_name VARCHAR(20) NOT NULL,
    u_patronymic VARCHAR(20) NOT NULL,
    u_surname VARCHAR(20) NOT NULL,
    u_phone VARCHAR(12) NULL,
    u_email VARCHAR(40) NULL,
    u_status ENUM('active','passive','lock','gold') DEFAULT 'passive',
    PRIMARY KEY (user_ID)
) ENGINE=InnoDB;

CREATE TABLE orders (
    order_ID INT(6) NOT NULL AUTO_INCREMENT,
    o_user_ID INT NOT NULL,
    o_book_ID INT NOT NULL,
    o_time DATETIME NOT NULL DEFAULT '0000-00-00 00:00:00',
    o_number INT(6) NOT NULL DEFAULT '0',
    PRIMARY KEY (order_ID),
    FOREIGN KEY (o_book_ID) REFERENCES books(book_ID) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (o_user_ID) REFERENCES users(user_ID) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Индекс (пример)
CREATE INDEX idx_user_name ON users (u_surname, u_name);

-- Заполнение
INSERT INTO catalogs (cat_ID, cat_name) VALUES
(1,'Программирование'),
(2,'Всемирная сеть'),
(3,'Базы данных'),
(4,'Сети'),
(5,'Мультимедиа');

INSERT INTO books (book_ID, b_name, b_author, b_year, b_price, b_count, b_cat_ID) VALUES
(1,'JavaScript в кармане','Рева О.Н.', 2018, 42.00, 10, 1),
(2,'Visual FoxPro 9.0','Клепинин В.Б.', 2017, 660.00, 2, 1),
(8,'Совершенный код','Макконнелл С.', 2017, 771.00, 1, 1),
(16,'Базы данных','Малыхина М.П.', 2016, 326.00, 2, 3),
(20,'Компьютерные сети','Танненбаум Э.', 2017, 630.00, 6, 4);

INSERT INTO users (user_ID, u_name, u_patronymic, u_surname, u_phone, u_email, u_status) VALUES
(1,'Александр','Валерьевич','Иванов','58-98-78','ivanov@email.ru','active'),
(3,'Игорь','Николаевич','Симонов','95-66-61','simonov@email.ru','active'),
(4,'Максим','Петрович','Кузнецов',NULL,'kuznetsov@email.ru','active'),
(6,'Александр','Александрович','Корнеев','89-78-36','korneev@email.ru','gold');

INSERT INTO orders (order_ID, o_user_ID, o_book_ID, o_time, o_number) VALUES
(1,3,8,'2009-01-04 10:39:38',1),
(2,6,10,'2009-02-10 09:40:29',2),
(3,1,20,'2009-02-18 13:41:05',4),
(4,4,20,'2009-03-10 18:20:00',1),
(5,3,20,'2009-03-17 19:15:36',1);

-- Примеры запросов для лаб
-- Макс и мин цена
SELECT MAX(b_price) AS maximum, MIN(b_price) AS minimum FROM books;

-- Группировка по каталогам
SELECT b_cat_ID, COUNT(*) AS books_count FROM books GROUP BY b_cat_ID;

-- JOIN: покупатели и заказы
SELECT u.u_surname, u.u_name, u.u_patronymic, o.order_ID, o.o_time
FROM users u
JOIN orders o ON u.user_ID = o.o_user_ID
ORDER BY u.u_surname;

-- Вложенный: книги из каталога 'Базы данных'
SELECT b_name, b_price FROM books
WHERE b_cat_ID = (SELECT cat_ID FROM catalogs WHERE cat_name = 'Базы данных');

-- Покупатели с менее чем 2 покупками
SELECT u.u_surname, u.u_name, COUNT(o.order_ID) AS orders_count
FROM users u
LEFT JOIN orders o ON u.user_ID = o.o_user_ID
GROUP BY u.user_ID
HAVING orders_count < 2;
