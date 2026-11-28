package ru.mirea.lab22;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Представление (View) для GUI RPN-калькулятора (MVC, Swing + AWT).
 */
public class CalculatorView extends JFrame {
    private final JTextField displayField;
    private final JLabel statusLabel;
    private final Map<String, JButton> buttons = new LinkedHashMap<>();

    public CalculatorView() {
        super("MyCalculator (RPN)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(340, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(6, 6));

        JPanel topPanel = new JPanel(new BorderLayout(4, 4));
        topPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 4, 8));

        displayField = new JTextField();
        displayField.setFont(new Font("Monospaced", Font.PLAIN, 22));
        displayField.setHorizontalAlignment(JTextField.LEFT);
        displayField.setToolTipText("Введите RPN-выражение через пробел, например: 2 3 +");
        topPanel.add(displayField, BorderLayout.CENTER);

        statusLabel = new JLabel("Введите выражение в ОПН (через пробел)");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(Color.DARK_GRAY);
        topPanel.add(statusLabel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(4, 4));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));

        JPanel controlRow = new JPanel(new GridLayout(1, 3, 4, 4));
        addButton(controlRow, "C", "C");
        addButton(controlRow, "Space", "Space");
        addButton(controlRow, "<-", "Backspace");
        centerPanel.add(controlRow, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(4, 4, 4, 4));
        String[] keys = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "+", "="
        };
        for (String key : keys) {
            addButton(grid, key, key);
        }
        centerPanel.add(grid, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);
    }

    private void addButton(JPanel panel, String label, String actionCommand) {
        JButton btn = new JButton(label);
        btn.setFont(new Font("SansSerif", Font.BOLD, 16));
        btn.setActionCommand(actionCommand);
        buttons.put(actionCommand, btn);
        panel.add(btn);
    }

    public void addButtonListener(ActionListener listener) {
        for (JButton btn : buttons.values()) {
            btn.addActionListener(listener);
        }
    }

    public void addDisplayEnterListener(ActionListener listener) {
        displayField.addActionListener(listener);
    }

    public String getDisplayText() {
        return displayField.getText();
    }

    public void setDisplayText(String text) {
        displayField.setText(text);
    }

    public void setStatus(String message, boolean isError) {
        statusLabel.setText(message);
        statusLabel.setForeground(isError ? new Color(180, 0, 0) : new Color(0, 110, 0));
    }
}
