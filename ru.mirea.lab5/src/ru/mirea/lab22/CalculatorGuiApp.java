package ru.mirea.lab22;

import javax.swing.SwingUtilities;

/**
 * Задание 2: Запуск графического RPN-калькулятора по шаблону MVC.
 */
public class CalculatorGuiApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RpnCalculatorModel model = new RpnCalculatorModel();
            CalculatorView view = new CalculatorView();
            new CalculatorController(model, view);
            view.setVisible(true);
        });
    }
}
