package ru.mirea.lab22;

import javax.swing.SwingUtilities;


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
