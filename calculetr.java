package lasst;

import java.awt.*;
import javax.swing.*;

public class calculetr extends JFrame {
    private final JTextField display = new JTextField();
    private double firstNumber = 0;
    private String operator = "";

    public calculetr() {
        super("Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLocationRelativeTo(null);

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] labels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String label : labels) {
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.addActionListener(e -> onButton(label));
            panel.add(button);
        }

        setLayout(new BorderLayout(5, 5));
        add(display, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);
    }

    private void onButton(String value) {
        if (value.matches("[0-9]")) {
            display.setText(display.getText().equals("0") ? value : display.getText() + value);
            return;
        }

        if (value.matches("[+*/-]")) {
            try {
                firstNumber = Double.parseDouble(display.getText());
                operator = value;
                display.setText("");
            } catch (NumberFormatException ex) {
                display.setText("Error");
            }
            return;
        }

        if (value.equals("=")) {
            calculate();
        } else if (value.equals("C")) {
            display.setText("");
            firstNumber = 0;
            operator = "";
        }
    }

    private void calculate() {
        if (operator.isEmpty()) {
            return;
        }

        try {
            double secondNumber = Double.parseDouble(display.getText());
            double result;

            if (operator.equals("+")) {
                result = firstNumber + secondNumber;
            } else if (operator.equals("-")) {
                result = firstNumber - secondNumber;
            } else if (operator.equals("*")) {
                result = firstNumber * secondNumber;
            } else if (operator.equals("/")) {
                if (secondNumber == 0) {
                    display.setText("Cannot divide by zero");
                    operator = "";
                    return;
                }
                result = firstNumber / secondNumber;
            } else {
                return;
            }

            display.setText(formatResult(result));
            operator = "";
        } catch (NumberFormatException ex) {
            display.setText("Error");
            operator = "";
        }
    }

    private String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        }
        return String.valueOf(result);
    }
}
