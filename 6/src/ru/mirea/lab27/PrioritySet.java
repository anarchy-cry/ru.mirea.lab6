package ru.mirea.lab27;

import java.util.HashSet;
import java.util.Set;

public class PrioritySet {

    static class Patient {
        String name;
        int priority;
        int num;

        Patient(String name, int priority, int num) {
            this.name = name;
            this.priority = priority;
            this.num = num;
        }

        public String toString() {
            return name + " (" + priority + ")";
        }
    }

    private Set<Patient> set = new HashSet<>();
    private int last = 0;

    public void enqueue(String name, int priority) {
        set.add(new Patient(name, priority, last));
        last++;
    }


    public Patient peek() {
        Patient best = null;
        for (Patient p : set) {
            if (best == null || p.priority > best.priority) {
                best = p;
            } else if (p.priority == best.priority && p.num < best.num) {
                best = p;
            }
        }
        return best;
    }

    public Patient dequeue() {
        Patient p = peek();
        if (p != null) set.remove(p);
        return p;
    }

    public int size() {
        return set.size();
    }

    public static void main(String[] args) {
        PrioritySet q = new PrioritySet();

        q.enqueue("Ослопова", 2);
        q.enqueue("Третьякова", 5);
        q.enqueue("Усачева", 1);
        q.enqueue("Попов", 9);
        q.enqueue("Гарибян", 5);
        q.enqueue("Карановский", 7);
        q.enqueue("Ильина", 3);
        q.enqueue("Ушаков", 9);
        q.enqueue("Блинова", 4);
        q.enqueue("Рябов", 6);

        System.out.println("Всего в очереди: " + q.size());
        System.out.println("Следующий: " + q.peek());

        for (int i = 1; i <= 6; i++) {
            System.out.println(i + ") " + q.dequeue());
        }
        System.out.println("Осталось: " + q.size());
    }
}
