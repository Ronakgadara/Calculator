package com.example.calculatorapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import java.util.Stack;

public class MainActivity extends AppCompatActivity {

    EditText etInput;
    String current = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etInput = findViewById(R.id.etInput);

        int[] numberIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};

        View.OnClickListener numberClick = v -> {
            Button b = (Button) v;
            current += b.getText().toString();
            etInput.setText(current);
        };
        for (int id : numberIds)
            findViewById(id).setOnClickListener(numberClick);

        findViewById(R.id.btnAdd).setOnClickListener(v -> appendOperator("+"));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> appendOperator("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> appendOperator("*"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> appendOperator("/"));
        findViewById(R.id.btnPer).setOnClickListener(v -> {
            // user taps % button — append % as a postfix marker
            if (!current.isEmpty() && !current.endsWith("%") && !endsWithOperator(current)) {
                current += "%";
                etInput.setText(current);
            }
        });

        findViewById(R.id.btn00).setOnClickListener(v -> {
            current += "00";
            etInput.setText(current);
        });

        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (current.isEmpty() || endsWithOperator(current)) {
                current += "0.";
            } else if (!getLastNumber(current).contains(".")) {
                current += ".";
            }
            etInput.setText(current);
        });

        findViewById(R.id.btnBack).setOnClickListener(v -> {
            if (current.length() > 0) {
                current = current.substring(0, current.length() - 1);
                etInput.setText(current);
            }
        });

        findViewById(R.id.btnClear).setOnClickListener(v -> {
            current = "";
            etInput.setText("");
        });

        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            if (!current.isEmpty()) {
                try {
                    double result = evaluateExpression(current);
                    String resultText = String.valueOf(result);
                    if (resultText.endsWith(".0"))
                        resultText = resultText.substring(0, resultText.length() - 2);
                    etInput.setText(resultText);
                    current = resultText;
                } catch (Exception e) {
                    etInput.setText("Error");
                    current = "";
                }
            }
        });
    }

    private void appendOperator(String op) {
        if (!current.isEmpty() && !endsWithOperator(current)) {
            current += op;
            etInput.setText(current);
        }
    }

    private boolean endsWithOperator(String s) {
        if (s.isEmpty()) return false;
        char last = s.charAt(s.length() - 1);
        return last == '+' || last == '-' || last == '*' || last == '/';
    }

    private String getLastNumber(String expr) {
        String[] parts = expr.split("[+\\-*/]");
        return parts.length > 0 ? parts[parts.length - 1] : "";
    }

    private double evaluateExpression(String expression) {
        expression = expression.replace("×", "*").replace("÷", "/");

        Stack<Double> numbers = new Stack<>();
        Stack<Character> ops = new Stack<>();
        Stack<Boolean> percentFlag = new Stack<>();

        int i = 0;
        while (i < expression.length()) {
            char c = expression.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                StringBuilder num = new StringBuilder();
                while (i < expression.length() &&
                        (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                    num.append(expression.charAt(i++));
                }

                boolean isPercent = false;
                if (i < expression.length() && expression.charAt(i) == '%') {
                    isPercent = true;
                    i++;
                }

                numbers.push(Double.parseDouble(num.toString()));
                percentFlag.push(isPercent);
                continue;
            }

            if (isOperator(c)) {
                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(c)) {
                    if (numbers.size() < 2) break;
                    char op = ops.pop();

                    double val2 = numbers.pop();
                    boolean val2IsPerc = percentFlag.pop();

                    double val1 = numbers.pop();
                    boolean val1IsPerc = percentFlag.pop();

                    double res = applyOp(val1, val1IsPerc, val2, val2IsPerc, op);
                    numbers.push(res);
                    percentFlag.push(false);
                }
                ops.push(c);
            }
            i++;
        }

        while (!ops.isEmpty()) {
            if (numbers.size() < 2) break;
            char op = ops.pop();

            double val2 = numbers.pop();
            boolean val2IsPerc = percentFlag.pop();

            double val1 = numbers.pop();
            boolean val1IsPerc = percentFlag.pop();

            double res = applyOp(val1, val1IsPerc, val2, val2IsPerc, op);
            numbers.push(res);
            percentFlag.push(false);
        }

        if (numbers.isEmpty()) return 0;

        double result = numbers.pop();
        boolean resultIsPerc = percentFlag.isEmpty() ? false : percentFlag.pop();
        if (resultIsPerc) return result / 100.0;

        return result;
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    private double applyOp(double a, boolean aIsPercent, double b, boolean bIsPercent, char op) {
        double left = aIsPercent ? a / 100.0 : a;

        if (bIsPercent) {
            switch (op) {
                case '+':
                    return left + (left * b / 100.0);
                case '-':
                    return left - (left * b / 100.0);
                case '*':
                    return left * (b / 100.0);
                case '/':
                    double denom = b / 100.0;
                    return denom == 0 ? 0 : left / denom;
                default:
                    return left;
            }
        } else {
            switch (op) {
                case '+':
                    return left + b;
                case '-':
                    return left - b;
                case '*':
                    return left * b;
                case '/':
                    return b == 0 ? 0 : left / b;
            }
        }

        return 0;
    }
}