package org.example.pytales.controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import org.example.pytales.GameState;
import org.example.pytales.SceneManager;

public class MainMenuController {

    @FXML
    public void onStartClick() {
        GameState.getInstance().reset();
        SceneManager.switchScene("dialogue_scene.fxml");
    }

    @FXML
    public void onLoadClick() {
        org.example.pytales.services.SaveService.loadGame();
        SceneManager.switchScene("dialogue_scene.fxml");
    }

    @FXML
    public void onExitClick() {
        Platform.exit();
        System.exit(0);
    }
}
