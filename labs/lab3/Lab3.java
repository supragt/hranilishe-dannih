public class Lab3 {
    public static void main(String[] args) {
        System.out.println("=== Лабы 4 и 5: БД book (создание, связи, индексы, запросы) ===");
        System.out.println("Полный SQL в book_database.sql — создаёт БД, таблицы с FK, индекс, данные и примеры запросов.\n");

        System.out.println("=== Симуляция результатов ===\n");

        System.out.println("MAX/MIN цена книг: maximum=771.00, minimum=42.00");
        System.out.println("Книг по каталогам: cat1=3, cat3=1, cat4=1 (в сокращённом наборе)");

        System.out.println("\nПокупатели и заказы:");
        System.out.println("Иванов Александр Валерьевич — заказ 3 (2009-02-18)");
        System.out.println("Корнеев Александр Александрович — заказ 2");
        System.out.println("Кузнецов Максим Петрович — заказ 4");
        System.out.println("Симонов Игорь Николаевич — заказы 1 и 5");

        System.out.println("\nКниги из каталога 'Базы данных': Базы данных (326.00)");

        System.out.println("\nПокупатели с <2 покупок: Иванов, Корнеев, Кузнецов");

        System.out.println("\nВсё готово. Запусти этот main в IntelliJ — сразу консоль.");
        System.out.println("Для реальной БД выполни SQL-скрипт в MySQL.");
    }
}
