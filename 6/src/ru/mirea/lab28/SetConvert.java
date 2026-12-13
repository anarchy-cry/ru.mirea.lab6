package ru.mirea.lab28;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetConvert {


    static <E> TreeSet<E> toTreeSet(Set<E> set) {
        TreeSet<E> res = new TreeSet<>();
        for (E e : set) {
            res.add(e);
        }
        return res;
    }

    public static void main(String[] args) {
        Set<Integer> nums = new HashSet<>();
        int[] arr = {250, 17, -4, 99, 1024, 3, 17, 68};
        for (int x : arr) nums.add(x);

        TreeSet<Integer> tree = toTreeSet(nums);
        System.out.println("было:  " + nums);
        System.out.println("стало: " + tree);
        System.out.println("мин " + tree.first() + ", макс " + tree.last());
    }
}
