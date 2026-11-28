package ru.mirea.lab22;

/**
 * Стек вещественных чисел на основе массива с защитой от переполнения
 * и выхода указателя вершины (sp) в некорректные отрицательные значения.
 */
public class DoubleStack {
    private final double[] data;
    private int sp; // индекс верхнего элемента (-1, если стек пуст)
    private final int capacity;

    public DoubleStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Размер стека должен быть положительным числом: " + capacity);
        }
        this.capacity = capacity;
        this.data = new double[capacity];
        this.sp = -1;
    }

    public void push(double value) {
        if (isFull()) {
            throw new IllegalStateException("Переполнение стека (максимальный размер: " + capacity + ")");
        }
        data[++sp] = value;
    }

    public double pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить POP для пустого стека");
        }
        return data[sp--];
    }

    public double peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить PEEK для пустого стека");
        }
        return data[sp];
    }

    public double peekAt(int index) {
        if (index < 0 || index > sp) {
            throw new IndexOutOfBoundsException("Некорректная позиция в стеке: " + index);
        }
        return data[index];
    }

    public void change(int index, double value) {
        if (index < 0 || index > sp) {
            throw new IndexOutOfBoundsException("Некорректная позиция в стеке: " + index);
        }
        data[index] = value;
    }

    public boolean isEmpty() {
        return sp == -1;
    }

    public boolean isFull() {
        return sp == capacity - 1;
    }

    public int count() {
        return sp + 1;
    }

    public int getSp() {
        return sp;
    }

    public void clear() {
        sp = -1;
    }

    public String display() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i <= sp; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(data[i]);
        }
        sb.append("]");
        return sb.toString();
    }
}
