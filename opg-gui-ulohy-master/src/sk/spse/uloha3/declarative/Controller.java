package sk.spse.uloha3.declarative;

import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class Controller {

    @FXML
    private ImageView logoImage;

    private boolean enlarged = false;

    @FXML
    private void onLogoEntered() {
        RotateTransition rotateTransition = new RotateTransition(Duration.millis(300), logoImage);
        rotateTransition.setToAngle(0);
        rotateTransition.play();
    }

    @FXML
    private void onLogoExited() {
        RotateTransition rotateTransition = new RotateTransition(Duration.millis(300), logoImage);
        rotateTransition.setToAngle(-15);
        rotateTransition.play();
    }

    @FXML
    private void onLogoClicked() {
        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(250), logoImage);

        if (enlarged) {
            scaleTransition.setToX(1.0);
            scaleTransition.setToY(1.0);
        } else {
            scaleTransition.setToX(1.2);
            scaleTransition.setToY(1.2);
        }

        enlarged = !enlarged;
        scaleTransition.play();
    }

    @FXML
    private void openLink() {
        Application.getAppHostServices().showDocument("https://www.spse-po.sk");
    }

    @FXML
    private void closeApp() {
        Platform.exit();
    }
}