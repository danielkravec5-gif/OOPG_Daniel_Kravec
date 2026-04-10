package sk.spse.uloha1.declarative;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField celsiusField;

    @FXML
    private TextField fahrenheitField;

    private boolean lock = false;

    @FXML
    private void onCelsiusTyped() {
        if (lock) return;
        lock = true;

        String s = normalize(celsiusField.getText());
        if (isIncompleteNumber(s)) {
            fahrenheitField.setText("");
            lock = false;
            return;
        }

        try {
            double c = Double.parseDouble(s);
            double f = c * 9.0 / 5.0 + 32.0;
            fahrenheitField.setText(formatNumber(f));
        } catch (NumberFormatException e) {
            fahrenheitField.setText("");
        }

        lock = false;
    }

    @FXML
    private void onFahrenheitTyped() {
        if (lock) return;
        lock = true;

        String s = normalize(fahrenheitField.getText());
        if (isIncompleteNumber(s)) {
            celsiusField.setText("");
            lock = false;
            return;
        }

        try {
            double f = Double.parseDouble(s);
            double c = (f - 32.0) * 5.0 / 9.0;
            celsiusField.setText(formatNumber(c));
        } catch (NumberFormatException e) {
            celsiusField.setText("");
        }

        lock = false;
    }

    private String normalize(String s) {
        return s == null ? "" : s.trim().replace(',', '.');
    }

    private boolean isIncompleteNumber(String s) {
        return s.isBlank() || s.equals("-") || s.equals(".") || s.equals("-.");
    }

    private String formatNumber(double x) {
        return String.valueOf(x);
    }
}