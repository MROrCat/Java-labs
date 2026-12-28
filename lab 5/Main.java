import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = readInt("Выберите пункт меню: ");
            System.out.println();

            try {
                switch (choice) {
                    case 1 -> demoTask1();
                    case 2 -> demoTask2();
                    case 3 -> demoTask3();
                    case 4 -> demoTask4();
                    case 5 -> demoTask5();
                    case 6 -> demoTask6();
                    case 7 -> demoTask7_1();
                    case 8 -> demoTask7_2();
                    case 0 -> {
                        System.out.println("Выход из программы.");
                        return;
                    }
                    default -> System.out.println("Нет такого пункта. Попробуйте снова.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка выполнения: " + e.getMessage());
            }
            System.out.println("\n----------------------------------------\n");
        }
    }

    private static void printMenu() {
        System.out.println("=== Лабораторная работа №5 (Вариант 8) ===");
        System.out.println("1. Задание 1: Дробь с кэшированием");
        System.out.println("2. Задание 2: Количество мяуканий кота");
        System.out.println("3. Задание 3: Пересечение списков L1 и L2");
        System.out.println("4. Задание 4: Лучшие ученики школы №50");
        System.out.println("5. Задание 5: Глухие согласные в нечетных словах");
        System.out.println("6. Задание 6: Проверка равенства участка очереди");
        System.out.println("7. Задание 7.1: Стрим Point -> Polyline");
        System.out.println("8. Задание 7.2: Стрим группировки людей из файла");
        System.out.println("0. Выход");
    }

    private static void demoTask1() {
        int num = readInt("Введите числитель: ");
        int den = readInt("Введите знаменатель: ");

        Fractionable fraction = new CachedFraction(new Fraction(num, den));
        System.out.println("Создана дробь: " + fraction);
        System.out.println("1-й вызов doubleValue(): " + fraction.doubleValue());
        System.out.println("2-й вызов doubleValue() (из кэша): " + fraction.doubleValue());

        int newNum = readInt("Введите новый числитель: ");
        fraction.setNumerator(newNum);
        System.out.println("После изменения числителя: " + fraction);
        System.out.println("3-й вызов doubleValue() (пересчет): " + fraction.doubleValue());
    }

    private static void demoTask2() {
        Cat cat = new Cat("Барсик");
        CountingCat countingCat = new CountingCat(cat);
        Meowable m = countingCat;

        System.out.println("Отправляем кота в метод meowsCare 3 раза...");
        Funs.meowsCare(m, m, m);

        System.out.println("Кот мяукал " + countingCat.getMeowCount() + " раз(а).");
    }

    private static void demoTask3() {
        List<Integer> l1 = List.of(1, 2, 3, 2, 4, 5, 3);
        List<Integer> l2 = List.of(3, 5, 7, 3, 2);
        ListTasks<Integer> task = new ListTasks<>(l1, l2);

        System.out.println(task);
        System.out.println("Общие элементы без повторов: " + task.getCommonElements());
    }

    private static void demoTask4() {
        ExamTask task = new ExamTask("exam.txt");
        System.out.println("Результат по файлу exam.txt:");
        task.solve();
    }

    private static void demoTask5() {
        SetTask task = new SetTask("text.txt");
        System.out.println("Глухие согласные во всех нечетных словах (text.txt):");
        System.out.println(task.findDeafConsonantsInOddWords());
    }

    private static void demoTask6() {
        List<Integer> data = List.of(10, 5, 5, 5, 20, 30);
        QueueTask<Integer> task = new QueueTask<>(data);
        System.out.println("Очередь: " + data);

        int i = readInt("Введите начальный индекс i (от 0 до 5): ");
        int j = readInt("Введите конечный индекс j (i < j <= 5): ");
        System.out.println("Элементы на участке [" + i + ", " + j + "] равны? -> " + task.isSegmentEqual(i, j));
    }

    private static void demoTask7_1() {
        List<Point> points = List.of(
                new Point(3, -4),
                new Point(1, -2),
                new Point(3, -4), // дубликат
                new Point(2, 5),
                new Point(1, 2)
        );
        System.out.println("Исходные точки: " + points);
        StreamTasks tasks = new StreamTasks("people.txt");
        Polyline polyline = tasks.buildPolyline(points);
        System.out.println("Результат: " + polyline);
    }

    private static void demoTask7_2() {
        StreamTasks tasks = new StreamTasks("people.txt");
        System.out.println("Группировка людей из people.txt:");
        System.out.println(tasks.groupPeopleByNumber());
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное целое число.");
            }
        }
    }
}
