package ru.mirea.lab22;
public class RpnCalculatorTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void assertAlmostEquals(String name, double expected, double actual) {
        if (Math.abs(expected - actual) < 1e-9) {
            System.out.println("[OK] " + name + " -> " + actual);
            passed++;
        } else {
            System.out.println("[FAIL] " + name + ": ожидалось " + expected + ", получено " + actual);
            failed++;
        }
    }

    private static void assertThrowsMessage(String name, Runnable action, String expectedSubstring) {
        try {
            action.run();
            System.out.println("[FAIL] " + name + ": исключение не выброшено");
            failed++;
        } catch (RuntimeException e) {
            if (e.getMessage() != null && e.getMessage().contains(expectedSubstring)) {
                System.out.println("[OK] " + name + " -> " + e.getMessage());
                passed++;
            } else {
                System.out.println("[FAIL] " + name + ": неожиданное сообщение: " + e.getMessage());
                failed++;
            }
        }
    }

    public static void main(String[] args) {
        RpnCalculatorModel calc = new RpnCalculatorModel();

        System.out.println("=== Тесты корректных RPN-выражений ===");
        assertAlmostEquals("2 3 +", 5.0, calc.evaluate("2 3 +"));
        assertAlmostEquals("2 3 * 4 5 * +", 26.0, calc.evaluate("2 3 * 4 5 * +"));
        assertAlmostEquals("2 3 4 5 6 * + - /", 2.0 / (3.0 - (4.0 + 5.0 * 6.0)), calc.evaluate("2 3 4 5 6 * + - /"));
        assertAlmostEquals("Дробные числа: 3.5 2 *", 7.0, calc.evaluate("3.5 2 *"));
        assertAlmostEquals("Отрицательные числа: -4 10 +", 6.0, calc.evaluate("-4 10 +"));
        assertAlmostEquals("Лишние пробелы:   10   2   -  ", 8.0, calc.evaluate("   10   2   -  "));
        assertAlmostEquals("Одно число: 42", 42.0, calc.evaluate("42"));

        System.out.println("\n=== Защита от дурака-пользователя ===");
        assertThrowsMessage("Избыток операций (1 2 + *)", () -> calc.evaluate("1 2 + *"),
                "Невозможно выполнить POP для пустого стека");
        assertThrowsMessage("Один оператор (+)", () -> calc.evaluate("+"),
                "Невозможно выполнить POP для пустого стека");
        assertThrowsMessage("Деление на ноль (5 0 /)", () -> calc.evaluate("5 0 /"),
                "Деление на ноль");
        assertThrowsMessage("Лишние операнды (1 2 3 +)", () -> calc.evaluate("1 2 3 +"),
                "лишние операнды");
        assertThrowsMessage("Пустая строка", () -> calc.evaluate("   "),
                "Пустое выражение");
        assertThrowsMessage("Null-выражение", () -> calc.evaluate(null),
                "Пустое выражение");
        assertThrowsMessage("Неизвестный токен (2 abc +)", () -> calc.evaluate("2 abc +"),
                "Некорректный токен");

        System.out.println("\n=== Защита от дурака-программиста (DoubleStack) ===");
        assertThrowsMessage("Отрицательная емкость стека", () -> new DoubleStack(-3),
                "положительным");
        assertThrowsMessage("Нулевая емкость стека", () -> new DoubleStack(0),
                "положительным");

        DoubleStack small = new DoubleStack(2);
        assertThrowsMessage("POP пустого стека", small::pop,
                "Невозможно выполнить POP для пустого стека");
        if (small.getSp() == -1) {
            System.out.println("[OK] После ошибки POP указатель sp остался равен -1 (не ушёл в -2)");
            passed++;
        } else {
            System.out.println("[FAIL] sp стал равен " + small.getSp());
            failed++;
        }

        small.push(10);
        small.push(20);
        assertThrowsMessage("Переполнение стека", () -> small.push(30),
                "Переполнение стека");
        assertThrowsMessage("Выход за границы в peekAt", () -> small.peekAt(5),
                "Некорректная позиция");

        RpnCalculatorModel tinyCalc = new RpnCalculatorModel(2);
        assertThrowsMessage("Переполнение стека в калькуляторе (1 2 3 + +)", () -> tinyCalc.evaluate("1 2 3 + +"),
                "Переполнение стека");

        System.out.println("\nИтого: пройдено " + passed + ", провалено " + failed);
        if (failed > 0) {
            System.exit(1);
        }
    }
}
