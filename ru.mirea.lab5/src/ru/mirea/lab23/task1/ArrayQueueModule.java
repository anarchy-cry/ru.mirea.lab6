package ru.mirea.lab23.task1;

public class ArrayQueueModule {
    private static final int INITIAL_CAPACITY = 8;
    private static Object[] elements = new Object[INITIAL_CAPACITY];
    private static int head = 0;
    private static int size = 0;

    private ArrayQueueModule() {
    }

    private static void ensureCapacity(int required) {
        if (required <= elements.length) {
            return;
        }
        Object[] next = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            next[i] = elements[(head + i) % elements.length];
        }
        elements = next;
        head = 0;
    }

    /**
     * Предусловие: element != null
     * Постусловие: size' = size + 1, a'_{size} = element,
     *              для всех i из [0, size - 1]: a'_i = a_i
     */
    public static void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Элемент очереди не может быть null");
        }
        ensureCapacity(size + 1);
        int tail = (head + size) % elements.length;
        elements[tail] = element;
        size++;
    }

    /**
     * Предусловие: size > 0
     * Постусловие: R = a_0, очередь не изменена (size' = size, a'_i = a_i)
     */
    public static Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }

    /**
     * Предусловие: size > 0
     * Постусловие: R = a_0, size' = size - 1,
     *              для всех i из [0, size' - 1]: a'_i = a_{i + 1}
     */
    public static Object dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }

    /**
     * Предусловие: true
     * Постусловие: R = size, очередь не изменена
     */
    public static int size() {
        return size;
    }

    /**
     * Предусловие: true
     * Постусловие: R = (size == 0), очередь не изменена
     */
    public static boolean isEmpty() {
        return size == 0;
    }

    /**
     * Предусловие: true
     * Постусловие: size' = 0
     */
    public static void clear() {
        elements = new Object[INITIAL_CAPACITY];
        head = 0;
        size = 0;
    }
}
