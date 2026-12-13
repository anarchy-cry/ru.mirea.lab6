package ru.mirea.lab28;

import java.util.HashMap;
import java.util.Map;

public class People {

    public static HashMap<String, String> createMap() {
        String[] last = {"Язев", "Белкина", "Петровский", "Усачева", "Журавлев",
                "Петрова", "Власов", "Егорова", "Данилов", "Щукина"};
        String[] first = {"Артем", "Ольга", "Никита", "Дарья", "Артем",
                "Ольга", "Артем", "Вера", "Артем", "Юлия"};
        HashMap<String, String> map = new HashMap<>();
        for (int i = 0; i < last.length; i++) {
            map.put(last[i], first[i]);
        }
        return map;
    }


    public static int getSameFirstNameCount(Map<String, String> map, String name) {
        int k = 0;
        for (String s : map.values()) {
            if (s.equals(name)) k++;
        }
        return k;
    }


    public static int getSameLastNameCount(Map<String, String> map, String lastName) {
        if (map.containsKey(lastName)) return 1;
        return 0;
    }

    public static void main(String[] args) {
        Map<String, String> map = createMap();
        int a = getSameFirstNameCount(map, "Артем");  // 4
        int b = getSameFirstNameCount(map, "Ольга");  // 2
        int c = getSameLastNameCount(map, "Савин");   // 1
        int d = getSameLastNameCount(map, "Пушкин");  // 0
    }
}
