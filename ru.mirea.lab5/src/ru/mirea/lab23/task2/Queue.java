package ru.mirea.lab23.task2;
public interface Queue {
    /**
     * Предусловие: element != null
     * Постусловие: n' = n + 1, a'_{n} = element,
     *              для всех i из [0, n - 1]: a'_i = a_i
     */
    void enqueue(Object element);

    /**
     * Предусловие: n > 0
     * Постусловие: R = a_0, состояние очереди не изменено
     */
    Object element();

    /**
     * Предусловие: n > 0
     * Постусловие: R = a_0, n' = n - 1,
     *              для всех i из [0, n' - 1]: a'_i = a_{i + 1}
     */
    Object dequeue();

    /**
     * Предусловие: true
     * Постусловие: R = n, состояние очереди не изменено
     */
    int size();

    /**
     * Предусловие: true
     * Постусловие: R = (n == 0), состояние очереди не изменено
     */
    boolean isEmpty();

    /**
     * Предусловие: true
     * Постусловие: n' = 0
     */
    void clear();
}
