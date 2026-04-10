package sk.spse.uloha3.declarative;

import javafx.application.HostServices;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Application extends javafx.application.Application {

    private static HostServices hostServices;

    @Override
    public void start(Stage stage) throws IOException {
        hostServices = getHostServices();

        FXMLLoader fxmlLoader = new FXMLLoader(Application.class.getResource("primary.fxml"));
        Parent root = fxmlLoader.load();

        Scene scene = new Scene(root);

        stage.setTitle("Declarative Application 3");
        stage.setScene(scene);
        stage.show();
    }

    public static HostServices getAppHostServices() {
        return hostServices;
    }
}