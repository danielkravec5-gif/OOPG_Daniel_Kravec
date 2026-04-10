package sk.spse.uloha1.procedural;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class Application extends javafx.application.Application {

    private boolean lock = false;

    private final DecimalFormat df;

    public Application() {
        DecimalFormatSymbols sym = new DecimalFormatSymbols(Locale.US);
        this.df = new DecimalFormat("0.##", sym);
    }

    @Override
    public void start(Stage stage) {
        TextField celsiusField = new TextField();
        celsiusField.setPrefWidth(260);

        TextField fahrenheitField = new TextField();
        fahrenheitField.setPrefWidth(260);

        HBox row1 = new HBox(12, new Label("Stupne Celsia:"), celsiusField, new Label("°C"));
        row1.setAlignment(Pos.CENTER_LEFT);

        HBox row2 = new HBox(12, new Label("Stupne Fahrenheita:"), fahrenheitField, new Label("°F"));
        row2.setAlignment(Pos.CENTER_LEFT);

        VBox root = new VBox(18, row1, row2);
        root.setPadding(new Insets(20));

        celsiusField.setOnKeyTyped(e -> {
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
                fahrenheitField.setText(df.format(f));
            } catch (NumberFormatException ex) {
                fahrenheitField.setText("");
            }

            lock = false;
        });

        fahrenheitField.setOnKeyTyped(e -> {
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
                celsiusField.setText(df.format(c));
            } catch (NumberFormatException ex) {
                celsiusField.setText("");
            }

            lock = false;
        });

        stage.setTitle("Procedural Application 1");
        stage.setScene(new Scene(root));
        stage.show();
    }

    private String normalize(String s) {
        return s == null ? "" : s.trim().replace(',', '.');
    }

    private boolean isIncompleteNumber(String s) {
        return s.isBlank() || s.equals("-") || s.equals(".") || s.equals("-.");
    }
}