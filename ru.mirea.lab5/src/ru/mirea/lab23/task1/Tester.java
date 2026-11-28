package ru.mirea.lab23.task1;

public class Tester {
    private static void check(String msg, boolean condition) {
        if (!condition) {
            throw new AssertionError("Ошибка теста: " + msg);
        }
        System.out.println("[OK] " + msg);
    }

    public static void main(String[] args) {
        System.out.println("=== Тест ArrayQueueModule ===");
        ArrayQueueModule.clear();
        check("Изначально пуста", ArrayQueueModule.isEmpty() && ArrayQueueModule.size() == 0);
        for (int i = 1; i <= 12; i++) {
            ArrayQueueModule.enqueue("M" + i);
        }
        check("Размер после 12 добавлений (с расширением)", ArrayQueueModule.size() == 12);
        check("Первый элемент M1", "M1".equals(ArrayQueueModule.element()));
        check("Извлечение M1", "M1".equals(ArrayQueueModule.dequeue()));
        check("Извлечение M2", "M2".equals(ArrayQueueModule.dequeue()));
        ArrayQueueModule.enqueue("M13");
        check("Размер стал 11", ArrayQueueModule.size() == 11);
        ArrayQueueModule.clear();
        check("После clear пуста", ArrayQueueModule.isEmpty());

        System.out.println("\n=== Тест ArrayQueueADT ===");
        ArrayQueueADT q1 = new ArrayQueueADT();
        ArrayQueueADT q2 = new ArrayQueueADT();
        ArrayQueueADT.enqueue(q1, 10);
        ArrayQueueADT.enqueue(q1, 20);
        ArrayQueueADT.enqueue(q2, 100);
        check("Независимость экземпляров q1 и q2",
                ArrayQueueADT.size(q1) == 2 && ArrayQueueADT.size(q2) == 1);
        check("q1.element == 10", Integer.valueOf(10).equals(ArrayQueueADT.element(q1)));
        check("q1.dequeue == 10", Integer.valueOf(10).equals(ArrayQueueADT.dequeue(q1)));
        check("q1.dequeue == 20", Integer.valueOf(20).equals(ArrayQueueADT.dequeue(q1)));
        check("q1 пуста, q2 нет", ArrayQueueADT.isEmpty(q1) && !ArrayQueueADT.isEmpty(q2));

        System.out.println("\n=== Тест ArrayQueue (циклический сдвиг + ошибки) ===");
        ArrayQueue queue = new ArrayQueue();
        for (int round = 0; round < 3; round++) {
            for (int i = 0; i < 6; i++) {
                queue.enqueue(round * 10 + i);
            }
            for (int i = 0; i < 6; i++) {
                int val = (int) queue.dequeue();
                if (val != round * 10 + i) {
                    throw new AssertionError("Нарушен порядок FIFO");
                }
            }
        }
        check("Циклические операции сохраняют FIFO", queue.isEmpty());

        boolean caughtEmpty = false;
        try {
            queue.dequeue();
        } catch (IllegalStateException e) {
            caughtEmpty = true;
        }
        check("Dequeue из пустой очереди бросает исключение", caughtEmpty);

        boolean caughtNull = false;
        try {
            queue.enqueue(null);
        } catch (IllegalArgumentException e) {
            caughtNull = true;
        }
        check("Enqueue(null) бросает исключение", caughtNull);

        System.out.println("\nВсе тесты задания 1 пройдены успешно!");
    }
}
