package ru.mirea.lab24.task1;

public class Complex {
    private int real;
    private int image;

    public Complex() {
        this(0, 0);
    }

    public Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    public int getReal() {
        return real;
    }

    public int getImage() {
        return image;
    }

    public Complex add(Complex other) {
        if (other == null) {
            throw new IllegalArgumentException("Второе комплексное число не может быть null");
        }
        return new Complex(this.real + other.real, this.image + other.image);
    }

    @Override
    public String toString() {
        if (image >= 0) {
            return real + " + " + image + "i";
        }
        return real + " - " + (-image) + "i";
    }
}
