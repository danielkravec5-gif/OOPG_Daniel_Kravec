package sk.spse.uloha2.declarative;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class Controller {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML private RadioButton muzRadio;
    @FXML private RadioButton zenaRadio;

    private final ToggleGroup pohlavieGroup = new ToggleGroup();

    @FXML
    public void initialize() {
        muzRadio.setToggleGroup(pohlavieGroup);
        zenaRadio.setToggleGroup(pohlavieGroup);
        muzRadio.setSelected(true);
    }

    @FXML
    private void onClose() {
        Platform.exit();
    }

    @FXML
    private void onRegister() {
        String meno = usernameField.getText().trim();
        String heslo = passwordField.getText();
        String pohlavie = ((RadioButton) pohlavieGroup.getSelectedToggle()).getText();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Registrácia užívateľa");
        alert.setHeaderText("Registrácia prebehla úspešne");
        alert.setContentText("Užívateľ " + meno + " (" + pohlavie + ") s heslom " + heslo + " bol pridaný do systému");
        alert.showAndWait();
    }
}