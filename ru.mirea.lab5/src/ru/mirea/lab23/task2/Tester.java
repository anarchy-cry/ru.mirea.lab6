package ru.mirea.lab23.task2;
public class Tester {
    private static void testQueue(String label, Queue q) {
        System.out.println("=== Тест: " + label + " ===");
        if (!q.isEmpty() || q.size() != 0) {
            throw new AssertionError("Новая очередь должна быть пуста");
        }
        for (int i = 1; i <= 15; i++) {
            q.enqueue("Элемент-" + i);
        }
        if (q.size() != 15 || !"Элемент-1".equals(q.element())) {
            throw new AssertionError("Неверное состояние после заполнения");
        }
        for (int i = 1; i <= 10; i++) {
            Object val = q.dequeue();
            if (!("Элемент-" + i).equals(val)) {
                throw new AssertionError("Ожидалось Элемент-" + i + ", получено " + val);
            }
        }
        if (q.size() != 5 || !"Элемент-11".equals(q.element())) {
            throw new AssertionError("Неверный остаток после 10 удалений");
        }
        q.clear();
        if (!q.isEmpty() || q.size() != 0) {
            throw new AssertionError("После clear очередь должна быть пуста");
        }
        q.enqueue("Новый");
        if (!"Новый".equals(q.dequeue()) || !q.isEmpty()) {
            throw new AssertionError("Некорректная работа после clear");
        }
        System.out.println("[OK] " + label + " прошла все проверки");
    }

    public static void main(String[] args) {
        testQueue("ArrayQueue", new ArrayQueue());
        testQueue("LinkedQueue", new LinkedQueue());
    }
}
