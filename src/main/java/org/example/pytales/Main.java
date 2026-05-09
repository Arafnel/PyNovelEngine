package org.example.pytales;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        SceneManager.setStage(primaryStage);
        primaryStage.setTitle("PyTales");
        SceneManager.switchScene("main_menu.fxml");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
