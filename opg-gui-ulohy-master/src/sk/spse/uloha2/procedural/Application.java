package sk.spse.uloha2.procedural;

import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Application extends javafx.application.Application {

    @Override
    public void start(Stage stage) {
        GridPane root = new GridPane();
        root.setHgap(12);
        root.setVgap(14);
        root.setPadding(new Insets(20));

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setMinWidth(150);
        col1.setHalignment(HPos.RIGHT);

        ColumnConstraints col2 = new ColumnConstraints();
        col2.setMinWidth(200);
        col2.setHalignment(HPos.LEFT);

        root.getColumnConstraints().addAll(col1, col2);

        Label usernameLabel = new Label("Užívateľské meno:");
        TextField usernameField = new TextField();
        usernameField.setPromptText("zadaj meno");
        usernameField.setPrefWidth(180);

        Label passwordLabel = new Label("Heslo:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("zadaj heslo");
        passwordField.setPrefWidth(180);

        Label genderLabel = new Label("Pohlavie:");
        RadioButton muzRadio = new RadioButton("Muž");
        RadioButton zenaRadio = new RadioButton("Žena");

        ToggleGroup pohlavieGroup = new ToggleGroup();
        muzRadio.setToggleGroup(pohlavieGroup);
        zenaRadio.setToggleGroup(pohlavieGroup);
        muzRadio.setSelected(true);

        HBox genderBox = new HBox(18, muzRadio, zenaRadio);
        genderBox.setAlignment(Pos.CENTER_LEFT);

        Separator separator = new Separator();

        Button registerBtn = new Button("Registrovať");
        Button closeBtn = new Button("Zavrieť");

        HBox buttons = new HBox(14, registerBtn, closeBtn);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        root.add(usernameLabel, 0, 0);
        root.add(usernameField, 1, 0);

        root.add(passwordLabel, 0, 1);
        root.add(passwordField, 1, 1);

        root.add(genderLabel, 0, 2);
        root.add(genderBox, 1, 2);

        root.add(separator, 0, 3, 2, 1);
        root.add(buttons, 0, 4, 2, 1);

        closeBtn.setOnAction(e -> Platform.exit());

        registerBtn.setOnAction(e -> {
            String meno = usernameField.getText().trim();
            String heslo = passwordField.getText();
            String pohlavie = ((RadioButton) pohlavieGroup.getSelectedToggle()).getText();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Registrácia užívateľa");
            alert.setHeaderText("Registrácia prebehla úspešne");
            alert.setContentText("Užívateľ " + meno + " (" + pohlavie + ") s heslom " + heslo + " bol pridaný do systému");
            alert.showAndWait();
        });

        stage.setTitle("Procedural Application 2");
        stage.setScene(new Scene(root));
        stage.show();
    }
}