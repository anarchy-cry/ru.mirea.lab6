package ru.mirea.lab24.task1;
public class Tester {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();

        Complex zero = factory.createComplex();
        Complex c1 = factory.createComplex(3, 4);
        Complex c2 = factory.createComplex(5, -2);

        System.out.println("По умолчанию: " + zero);
        System.out.println("c1 = " + c1);
        System.out.println("c2 = " + c2);
        System.out.println("c1 + c2 = " + c1.add(c2));

        try {
            c1.add(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Обработка исключения: " + e.getMessage());
        }
    }
}
