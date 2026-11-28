package ru.mirea.lab22;

import java.util.Scanner;


public class RpnConsoleApp {
    public static void main(String[] args) {
        RpnCalculatorModel model = new RpnCalculatorModel();
        Scanner sc = new Scanner(System.in);

        System.out.println("RPN-калькулятор (обратная польская запись)");
        System.out.println("Вводите числа и операторы (+, -, *, /) через пробел. Например: 2 3 * 4 5 * +");
        System.out.println("Для выхода введите: exit");

        while (true) {
            System.out.print("> ");
            if (!sc.hasNextLine()) {
                break;
            }
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) {
                break;
            }
            if (line.isEmpty()) {
                continue;
            }
            try {
                double result = model.evaluate(line);
                System.out.println("= " + RpnCalculatorModel.formatNumber(result));
            } catch (RuntimeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
