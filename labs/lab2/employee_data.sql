-- Лабораторная работа 2: Основы MySQL
-- Запускать в MySQL клиенте или через JDBC

-- Создание базы (если нужно)
CREATE DATABASE IF NOT EXISTS employees CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE employees;

-- Создание таблицы
DROP TABLE IF EXISTS employee_data;
CREATE TABLE employee_data (
    emp_id INT UNSIGNED NOT NULL AUTO_INCREMENT PRIMARY KEY,
    f_name VARCHAR(20),
    l_name VARCHAR(20),
    title VARCHAR(30),
    age INT,
    yos INT,
    salary INT,
    perks INT,
    email VARCHAR(60)
);

-- Вставка данных
INSERT INTO employee_data (f_name, l_name, title, age, yos, salary, perks, email)
VALUES
('Михаил', 'Петров', 'директор', 28, 4, 200000, 50000, 'misha@yandex.ru'),
('Анна', 'Иванова', 'бухгалтер', 35, 7, 150000, 20000, 'anna@yandex.ru'),
('Сергей', 'Сидоров', 'разработчик', 25, 2, 180000, 30000, 'sergey@yandex.ru'),
('Ольга', 'Кузнецова', 'менеджер', 32, 5, 160000, 25000, 'olga@yandex.ru'),
('Дмитрий', 'Смирнов', 'аналитик', 29, 3, 170000, 28000, 'dmitry@yandex.ru'),
('Елена', 'Попова', 'дизайнер', 27, 1, 140000, 15000, 'elena@yandex.ru'),
('Алексей', 'Васильев', 'тестировщик', 30, 4, 155000, 22000, 'alexey@yandex.ru'),
('Мария', 'Соколова', 'HR', 34, 6, 145000, 18000, 'maria@yandex.ru'),
('Иван', 'Морозов', 'админ', 26, 2, 165000, 24000, 'ivan@yandex.ru'),
('Татьяна', 'Лебедева', 'секретарь', 31, 3, 120000, 10000, 'tatyana@yandex.ru'),
('Николай', 'Козлов', 'продавец', 40, 10, 130000, 12000, 'nikolay@yandex.ru');

-- Запросы
SELECT f_name, l_name, email FROM employee_data;
SELECT f_name, l_name, title FROM employee_data;
SELECT * FROM employee_data;
