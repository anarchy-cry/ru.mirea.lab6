package ru.mirea.lab23.task2;
public class ArrayQueue extends AbstractQueue {
    private static final int INITIAL_CAPACITY = 8;
    private Object[] elements = new Object[INITIAL_CAPACITY];
    private int head = 0;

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

    @Override
    protected void enqueueImpl(Object element) {
        ensureCapacity(size + 1);
        int tail = (head + size) % elements.length;
        elements[tail] = element;
    }

    @Override
    protected Object elementImpl() {
        return elements[head];
    }

    @Override
    protected Object dequeueImpl() {
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        return result;
    }

    @Override
    protected void clearImpl() {
        elements = new Object[INITIAL_CAPACITY];
        head = 0;
    }
}
