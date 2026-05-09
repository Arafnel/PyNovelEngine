package org.example.pytales.controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import org.example.pytales.SceneManager;

public class MainMenuController {

    @FXML
    public void onStartClick() {
        SceneManager.switchScene("dialogue_scene.fxml");
    }

    @FXML
    public void onExitClick() {
        Platform.exit();
        System.exit(0);
    }
}
