package ru.mirea.lab23.task1;

public class ArrayQueueADT {
    private static final int INITIAL_CAPACITY = 8;
    private Object[] elements = new Object[INITIAL_CAPACITY];
    private int head = 0;
    private int size = 0;

    private static void checkQueue(ArrayQueueADT queue) {
        if (queue == null) {
            throw new IllegalArgumentException("Ссылка на очередь не может быть null");
        }
    }

    private static void ensureCapacity(ArrayQueueADT queue, int required) {
        if (required <= queue.elements.length) {
            return;
        }
        Object[] next = new Object[queue.elements.length * 2];
        for (int i = 0; i < queue.size; i++) {
            next[i] = queue.elements[(queue.head + i) % queue.elements.length];
        }
        queue.elements = next;
        queue.head = 0;
    }

    /**
     * Предусловие: queue != null && element != null
     * Постусловие: queue.size' = queue.size + 1, a'_{queue.size} = element,
     *              для всех i из [0, queue.size - 1]: a'_i = a_i
     */
    public static void enqueue(ArrayQueueADT queue, Object element) {
        checkQueue(queue);
        if (element == null) {
            throw new IllegalArgumentException("Элемент очереди не может быть null");
        }
        ensureCapacity(queue, queue.size + 1);
        int tail = (queue.head + queue.size) % queue.elements.length;
        queue.elements[tail] = element;
        queue.size++;
    }

    /**
     * Предусловие: queue != null && queue.size > 0
     * Постусловие: R = a_0, очередь не изменена
     */
    public static Object element(ArrayQueueADT queue) {
        checkQueue(queue);
        if (isEmpty(queue)) {
            throw new IllegalStateException("Очередь пуста");
        }
        return queue.elements[queue.head];
    }

    /**
     * Предусловие: queue != null && queue.size > 0
     * Постусловие: R = a_0, queue.size' = queue.size - 1,
     *              для всех i из [0, queue.size' - 1]: a'_i = a_{i + 1}
     */
    public static Object dequeue(ArrayQueueADT queue) {
        checkQueue(queue);
        if (isEmpty(queue)) {
            throw new IllegalStateException("Очередь пуста");
        }
        Object result = queue.elements[queue.head];
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        return result;
    }

    /**
     * Предусловие: queue != null
     * Постусловие: R = queue.size, очередь не изменена
     */
    public static int size(ArrayQueueADT queue) {
        checkQueue(queue);
        return queue.size;
    }

    /**
     * Предусловие: queue != null
     * Постусловие: R = (queue.size == 0), очередь не изменена
     */
    public static boolean isEmpty(ArrayQueueADT queue) {
        checkQueue(queue);
        return queue.size == 0;
    }

    /**
     * Предусловие: queue != null
     * Постусловие: queue.size' = 0
     */
    public static void clear(ArrayQueueADT queue) {
        checkQueue(queue);
        queue.elements = new Object[INITIAL_CAPACITY];
        queue.head = 0;
        queue.size = 0;
    }
}
