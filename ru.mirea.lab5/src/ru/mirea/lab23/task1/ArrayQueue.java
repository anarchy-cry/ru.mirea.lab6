package ru.mirea.lab23.task1;
public class ArrayQueue {
    private static final int INITIAL_CAPACITY = 8;
    private Object[] elements = new Object[INITIAL_CAPACITY];
    private int head = 0;
    private int size = 0;

    private void ensureCapacity(int required) {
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


    public void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Элемент очереди не может быть null");
        }
        ensureCapacity(size + 1);
        int tail = (head + size) % elements.length;
        elements[tail] = element;
        size++;
    }


    public Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }


    public Object dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return result;
    }


    public int size() {
        return size;
    }


    public boolean isEmpty() {
        return size == 0;
    }


    public void clear() {
        elements = new Object[INITIAL_CAPACITY];
        head = 0;
        size = 0;
    }
}
