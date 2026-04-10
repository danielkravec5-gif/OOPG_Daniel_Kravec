package sk.spse.uloha4.declarative;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.util.Random;

public class Controller {

    @FXML
    private VBox vbox1;

    @FXML
    private VBox vbox2;

    @FXML
    private VBox vbox3;

    @FXML
    private VBox vbox4;

    @FXML
    private ImageView image1;

    @FXML
    private ImageView image2;

    @FXML
    private ImageView image3;

    @FXML
    private ImageView image4;

    private final Random random = new Random();

    @FXML
    private void onRandomize() {
        vbox1.setStyle("-fx-background-color: " + getRandomColor() + ";");
        vbox2.setStyle("-fx-background-color: " + getRandomColor() + ";");
        vbox3.setStyle("-fx-background-color: " + getRandomColor() + ";");
        vbox4.setStyle("-fx-background-color: " + getRandomColor() + ";");

        randomizeImage(image1);
        randomizeImage(image2);
        randomizeImage(image3);
        randomizeImage(image4);
    }

    @FXML
    private void onClose() {
        Platform.exit();
    }

    private void randomizeImage(ImageView imageView) {
        imageView.setFitWidth(30 + random.nextInt(111));
        imageView.setFitHeight(20 + random.nextInt(141));
        imageView.setOpacity(0.2 + random.nextDouble() * 0.8);
        imageView.setRotate(random.nextInt(181) - 90);
    }

    private String getRandomColor() {
        int r = random.nextInt(256);
        int g = random.nextInt(256);
        int b = random.nextInt(256);
        return String.format("#%02X%02X%02X", r, g, b);
    }
}