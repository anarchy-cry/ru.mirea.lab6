package ru.mirea.lab28;

public class DoubleHashTable<V> {
    private Double[] keys;
    private Object[] values;
    private boolean[] deleted;
    private int count;

    public DoubleHashTable(int size) {
        create(size);
    }

    private void create(int size) {
        keys = new Double[size];
        values = new Object[size];
        deleted = new boolean[size];
        count = 0;
    }


    private int hash(double key) {
        double part = key - Math.floor(key);
        int h = (int) (part * keys.length);
        return h % keys.length;
    }

    private int find(double key) {
        int i = hash(key);
        for (int step = 0; step < keys.length; step++) {
            if (keys[i] == null && !deleted[i]) return -1;
            if (keys[i] != null && keys[i] == key) return i;
            i = (i + 1) % keys.length;
        }
        return -1;
    }

    public void put(double key, V value) {
        int pos = find(key);
        if (pos != -1) {
            values[pos] = value;
            return;
        }
        if (count + 1 > keys.length * 0.75) {
            grow();
        }
        int i = hash(key);
        while (keys[i] != null) {
            i = (i + 1) % keys.length;
        }
        keys[i] = key;
        values[i] = value;
        deleted[i] = false;
        count++;
    }

    private void grow() {
        Double[] oldKeys = keys;
        Object[] oldValues = values;
        create(oldKeys.length * 2);

        for (int i = 0; i < oldKeys.length; i++) {
            if (oldKeys[i] != null) {
                put(oldKeys[i], (V) oldValues[i]);
            }
        }
        System.out.println("размер теперь " + keys.length);
    }

    public V get(double key) {
        int i = find(key);
        if (i == -1) return null;
        return (V) values[i];
    }

    public V remove(double key) {
        int i = find(key);
        if (i == -1) return null;
        V res = (V) values[i];
        keys[i] = null;
        values[i] = null;
        deleted[i] = true;
        count--;
        return res;
    }

    public int size() {
        return count;
    }

    public void print() {
        for (int i = 0; i < keys.length; i++) {
            if (keys[i] != null) {
                System.out.printf("%2d) %8.3f  %s%n", i, keys[i], values[i]);
            }
        }
    }

    public static void main(String[] args) {
        DoubleHashTable<String> t = new DoubleHashTable<>(8);
        t.put(3.14, "пи");
        t.put(2.718, "e");
        t.put(1.414, "корень из 2");
        t.put(9.81, "g");
        t.put(1.618, "золотое сечение");
        t.put(-273.15, "абсолютный ноль");
        t.put(36.6, "температура");
        t.put(0.5, "половина");
        t.print();
        System.out.println("всего " + t.size());

        System.out.println();
        System.out.println("9.81 - " + t.get(9.81));
        System.out.println("7.77 - " + t.get(7.77));
        System.out.println("удаляем 3.14 - " + t.remove(3.14));
        System.out.println("3.14 - " + t.get(3.14));
        System.out.println("всего " + t.size());


        t.put(0.3, "три десятых");
        System.out.println("0.3 - " + t.get(0.3));
        System.out.println("0.1 + 0.2 - " + t.get(0.1 + 0.2));
    }
}
