package ru.mirea.lab22;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Контроллер (MVC), связывающий CalculatorView и RpnCalculatorModel.
 */
public class CalculatorController implements ActionListener {
    private final RpnCalculatorModel model;
    private final CalculatorView view;

    public CalculatorController(RpnCalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
        this.view.addButtonListener(this);
        this.view.addDisplayEnterListener(e -> calculate());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        model.setCurrentInput(view.getDisplayText());

        switch (cmd) {
            case "C":
                model.clearInput();
                view.setDisplayText("");
                view.setStatus("Очищено", false);
                break;
            case "Backspace":
                model.backspace();
                view.setDisplayText(model.getCurrentInput());
                break;
            case "Space":
                if (!model.getCurrentInput().endsWith(" ") && !model.getCurrentInput().isEmpty()) {
                    model.appendToken(" ");
                    view.setDisplayText(model.getCurrentInput());
                }
                break;
            case "=":
                calculate();
                break;
            case "+":
            case "-":
            case "*":
            case "/":
                appendOperator(cmd);
                break;
            default:
                model.appendToken(cmd);
                view.setDisplayText(model.getCurrentInput());
                break;
        }
    }

    private void appendOperator(String op) {
        String current = model.getCurrentInput();
        if (!current.isEmpty() && !current.endsWith(" ")) {
            model.appendToken(" ");
        }
        model.appendToken(op + " ");
        view.setDisplayText(model.getCurrentInput());
    }

    private void calculate() {
        String expression = view.getDisplayText();
        model.setCurrentInput(expression);
        try {
            double result = model.evaluate(expression);
            String formatted = RpnCalculatorModel.formatNumber(result);
            model.setCurrentInput(formatted);
            view.setDisplayText(formatted);
            view.setStatus("OK: " + expression.trim() + " = " + formatted, false);
        } catch (RuntimeException ex) {
            view.setStatus("Ошибка: " + ex.getMessage(), true);
        }
    }
}
