package ru.mirea.lab22;

/**
 * Модель (MVC) калькулятора выражений в обратной польской нотации (RPN).
 */
public class RpnCalculatorModel {
    private static final int DEFAULT_STACK_SIZE = 128;
    private final int stackCapacity;
    private String currentInput = "";
    private Double lastResult = null;

    public RpnCalculatorModel() {
        this(DEFAULT_STACK_SIZE);
    }

    public RpnCalculatorModel(int stackCapacity) {
        if (stackCapacity <= 0) {
            throw new IllegalArgumentException("Емкость стека должна быть > 0");
        }
        this.stackCapacity = stackCapacity;
    }

    public double evaluate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Пустое выражение");
        }

        DoubleStack stack = new DoubleStack(stackCapacity);
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (isOperator(token)) {
                double right = stack.pop();
                double left = stack.pop();
                double res = applyOperator(left, right, token);
                stack.push(res);
            } else {
                double number;
                try {
                    number = Double.parseDouble(token);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Некорректный токен: '" + token + "'");
                }
                if (Double.isNaN(number) || Double.isInfinite(number)) {
                    throw new IllegalArgumentException("Недопустимое число: " + token);
                }
                stack.push(number);
            }
        }

        double result = stack.pop();
        if (!stack.isEmpty()) {
            throw new IllegalArgumentException("Некорректное выражение: в стеке остались лишние операнды (" + stack.count() + ")");
        }
        lastResult = result;
        return result;
    }

    private boolean isOperator(String token) {
        return "+".equals(token) || "-".equals(token) || "*".equals(token) || "/".equals(token);
    }

    private double applyOperator(double left, double right, String op) {
        switch (op) {
            case "+":
                return left + right;
            case "-":
                return left - right;
            case "*":
                return left * right;
            case "/":
                if (right == 0.0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                return left / right;
            default:
                throw new IllegalArgumentException("Неизвестная операция: " + op);
        }
    }

    public String getCurrentInput() {
        return currentInput;
    }

    public void setCurrentInput(String input) {
        this.currentInput = input == null ? "" : input;
    }

    public void appendToken(String text) {
        currentInput += text;
    }

    public void backspace() {
        if (!currentInput.isEmpty()) {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
        }
    }

    public void clearInput() {
        currentInput = "";
        lastResult = null;
    }

    public Double getLastResult() {
        return lastResult;
    }

    public static String formatNumber(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
