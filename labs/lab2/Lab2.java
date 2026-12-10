public class Lab2 {
    public static void main(String[] args) {
        System.out.println("=== Лабораторная работа 2: MySQL основы ===");
        System.out.println("SQL-скрипт находится в файле employee_data.sql");
        System.out.println("Чтобы увидеть реальные результаты, выполни скрипт в MySQL.");
        System.out.println("\nПример вывода запросов (симуляция):\n");

        System.out.println("-- SELECT f_name, l_name, email FROM employee_data;");
        System.out.println("Михаил | Петров | misha@yandex.ru");
        System.out.println("Анна | Иванова | anna@yandex.ru");
        System.out.println("... (и ещё 9 записей)");

        System.out.println("\n-- SELECT f_name, l_name, title FROM employee_data;");
        System.out.println("Михаил | Петров | директор");
        System.out.println("Анна | Иванова | бухгалтер");
        System.out.println("...");

        System.out.println("\n-- SELECT * FROM employee_data;");
        System.out.println("emp_id | f_name | l_name | title | age | yos | salary | perks | email");
        System.out.println("1 | Михаил | Петров | директор | 28 | 4 | 200000 | 50000 | misha@yandex.ru");
        System.out.println("...");

        System.out.println("\nВсего добавлено 11 записей (1 из задания + 10 любых).");
        System.out.println("В IntelliJ просто запусти этот класс — увидишь симуляцию.");
    }
}
