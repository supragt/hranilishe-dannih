import java.util.*;
import java.text.DecimalFormat;
import java.util.stream.Collectors;

public class Lab1 {
    static class Employee {
        String date;
        int tabNumber;
        String name;
        int children;
        double nachisleno;
        double blagotvor;
        double stroit;
        double podohodny;
        double kVydache;

        Employee(String date, int tabNumber, String name, int children, double nachisleno, double blagotvor, double stroit) {
            this.date = date;
            this.tabNumber = tabNumber;
            this.name = name;
            this.children = children;
            this.nachisleno = nachisleno;
            this.blagotvor = blagotvor;
            this.stroit = stroit;
        }

        void calculate(double indVych, double detVych) {
            double taxable = nachisleno - indVych - children * detVych - blagotvor - stroit;
            if (taxable < 0) taxable = 0;
            podohodny = Math.round(0.13 * taxable * 100.0) / 100.0;
            kVydache = Math.round((nachisleno - podohodny - blagotvor) * 100.0) / 100.0;
        }

        @Override
        public String toString() {
            DecimalFormat df = new DecimalFormat("#,##0.00");
            return String.format("%-10s %-5d %-15s %-3d %-12s %-12s %-12s %-12s %-12s",
                    date, tabNumber, name, children,
                    df.format(nachisleno) + "р.",
                    df.format(blagotvor) + "р.",
                    df.format(stroit) + "р.",
                    df.format(podohodny) + "р.",
                    df.format(kVydache) + "р.");
        }
    }

    public static void main(String[] args) {
        double indVych = 400.00; // индивидуальный вычет (J2)
        double detVych = 300.00; // детский вычет (K2)

        List<Employee> employees = new ArrayList<>();

        // Январь
        employees.add(new Employee("05.01.04", 145, "Иванов И.П.", 2, 7450.00, 500.00, 0.00));
        employees.add(new Employee("05.01.04", 123, "Карцев П.Р.", 1, 5800.00, 0.00, 1450.00));
        employees.add(new Employee("05.01.04", 432, "Авдеев А.С.", 3, 6560.00, 50.00, 0.00));
        employees.add(new Employee("05.01.04", 178, "Якушев А.Р.", 1, 8760.00, 300.00, 0.00));

        // Февраль (произвольные изменения)
        employees.add(new Employee("05.02.04", 145, "Иванов И.П.", 2, 7600.00, 450.00, 100.00));
        employees.add(new Employee("05.02.04", 123, "Карцев П.Р.", 1, 5900.00, 50.00, 1300.00));
        employees.add(new Employee("05.02.04", 432, "Авдеев А.С.", 3, 6700.00, 70.00, 0.00));
        employees.add(new Employee("05.02.04", 178, "Якушев А.Р.", 1, 8900.00, 250.00, 200.00));

        // Март (произвольные изменения)
        employees.add(new Employee("05.03.04", 145, "Иванов И.П.", 2, 7550.00, 520.00, 0.00));
        employees.add(new Employee("05.03.04", 123, "Карцев П.Р.", 1, 5700.00, 0.00, 1500.00));
        employees.add(new Employee("05.03.04", 432, "Авдеев А.С.", 3, 6650.00, 40.00, 50.00));
        employees.add(new Employee("05.03.04", 178, "Якушев А.Р.", 1, 8800.00, 280.00, 0.00));

        for (Employee e : employees) {
            e.calculate(indVych, detVych);
        }

        System.out.println("=== ИСХОДНАЯ ТАБЛИЦА (с расчетами) ===");
        printHeader();
        for (Employee e : employees) {
            System.out.println(e);
        }

        // Сортировка по фамилии, затем по дате
        employees.sort(Comparator.comparing((Employee e) -> e.name).thenComparing(e -> e.date));

        System.out.println("\n=== ОТСОРТИРОВАННАЯ ТАБЛИЦА (по ФИО и дате) ===");
        printHeader();
        for (Employee e : employees) {
            System.out.println(e);
        }

        // Промежуточные итоги по сотрудникам
        System.out.println("\n=== ПРОМЕЖУТОЧНЫЕ ИТОГИ ПО СОТРУДНИКАМ ===");
        Map<String, double[]> totals = new LinkedHashMap<>();
        for (Employee e : employees) {
            totals.putIfAbsent(e.name, new double[5]);
            double[] t = totals.get(e.name);
            t[0] += e.nachisleno;
            t[1] += e.blagotvor;
            t[2] += e.stroit;
            t[3] += e.podohodny;
            t[4] += e.kVydache;
        }

        DecimalFormat df = new DecimalFormat("#,##0.00");
        for (Map.Entry<String, double[]> entry : totals.entrySet()) {
            double[] t = entry.getValue();
            System.out.printf("ИТОГО %s: Начислено=%sр. Благотв.=%sр. Строит.=%sр. Подох.=%sр. К выдаче=%sр.%n",
                    entry.getKey(), df.format(t[0]), df.format(t[1]), df.format(t[2]), df.format(t[3]), df.format(t[4]));
        }

        // Фильтр: только те, у кого строительство > 0
        System.out.println("\n=== ФИЛЬТР: Строительство жилья > 0 ===");
        printHeader();
        for (Employee e : employees) {
            if (e.stroit > 0) {
                System.out.println(e);
            }
        }

        // Фильтр по конкретному сотруднику (например, Карцев)
        System.out.println("\n=== ФИЛЬТР: Только Карцев П.Р. ===");
        printHeader();
        for (Employee e : employees) {
            if (e.name.equals("Карцев П.Р.")) {
                System.out.println(e);
            }
        }

        System.out.println("\n=== ПРИМЕЧАНИЕ ===");
        System.out.println("Диаграммы (круговая по 'К выдаче', и другие) в Excel делаются через Мастер диаграмм.");
        System.out.println("Здесь в консоли выведены все расчеты, сортировка, итоги и фильтры.");
        System.out.println("Индивидуальный вычет принят 400р., детский 300р. (можно изменить в коде).");
    }

    private static void printHeader() {
        System.out.println(String.format("%-10s %-5s %-15s %-3s %-12s %-12s %-12s %-12s %-12s",
                "Дата", "Таб", "Фамилия И.О.", "Дет", "Начислено", "Благотв.", "Строит.", "Подох.", "К выдаче"));
    }
}
