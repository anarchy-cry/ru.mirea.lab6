package ru.mirea.lab27;

public class hashtab {
    private int size;
    private Integer[] keys;
    private String[] values;
    private boolean[] deleted;

    public hashtab(int size) {
        hashtabInit(size);
    }

    public void hashtabInit(int size) {
        this.size = size;
        keys = new Integer[size];
        values = new String[size];
        deleted = new boolean[size];
    }

    public int hashtabHash(int key) {
        return Math.abs(key % size);
    }

    public boolean hashtabAdd(int key, String value) {
        int pos = hashtabLookup(key);
        if (pos != -1) {
            values[pos] = value;
            return true;
        }
        int i = hashtabHash(key);
        for (int step = 0; step < size; step++) {
            if (keys[i] == null) {
                keys[i] = key;
                values[i] = value;
                deleted[i] = false;
                return true;
            }
            i = (i + 1) % size;
        }
        System.out.println("Таблица заполнена, " + key + " не добавлен");
        return false;
    }


    public int hashtabLookup(int key) {
        int i = hashtabHash(key);
        for (int step = 0; step < size; step++) {
            if (keys[i] == null && !deleted[i]) {
                return -1;
            }
            if (keys[i] != null && keys[i] == key) {
                return i;
            }
            i = (i + 1) % size;
        }
        return -1;
    }

    public String hashtabDelete(int key) {
        int i = hashtabLookup(key);
        if (i == -1) {
            return null;
        }
        String res = values[i];
        keys[i] = null;
        values[i] = null;
        deleted[i] = true;
        return res;
    }

    public void show() {
        for (int i = 0; i < size; i++) {
            if (keys[i] != null)
                System.out.println(i + "\t" + keys[i] + "\t" + values[i] + "\t(хеш " + hashtabHash(keys[i]) + ")");
            else
                System.out.println(i + "\t-");
        }
    }

    public static void main(String[] args) {
        hashtab t = new hashtab(13);


        int[] nums = {1204, 1217, 1350, 1111, 1408, 1523, 1099, 1672, 1230, 1745};
        String[] names = {"Гарибян", "Дубовецкий", "Климов", "Усачева", "Хамидуллин",
                "Ершов", "Лаптева", "Ослопова", "Быков", "Шапаренко"};
        for (int i = 0; i < nums.length; i++) {
            t.hashtabAdd(nums[i], names[i]);
        }
        t.show();

        System.out.println();
        int[] search = {1217, 1745, 5555};
        for (int key : search) {
            int pos = t.hashtabLookup(key);
            if (pos == -1)
                System.out.println("Ключа " + key + " нет");
            else
                System.out.println("Ключ " + key + " в ячейке " + pos + ": " + t.values[pos]);
        }

        System.out.println("\nУдалили 1217: " + t.hashtabDelete(1217));
        System.out.println("Удалили 5555: " + t.hashtabDelete(5555));

        System.out.println("1230 в ячейке " + t.hashtabLookup(1230));
        System.out.println();
        t.show();
    }
}
