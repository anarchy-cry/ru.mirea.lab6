package ru.mirea.lab24.task2;
public class VictorianChair implements Chair {
    private final int age;

    public VictorianChair(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String getDescription() {
        return "Викторианский стул (возраст: " + age + " лет)";
    }
}
