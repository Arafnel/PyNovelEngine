package org.example.pytales.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.pytales.GameState;
import org.example.pytales.SceneManager;

public class ResultController {

    @FXML
    private Label scoreLabel;
    @FXML
    private Label correctAnswersLabel;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        GameState state = GameState.getInstance();
        scoreLabel.setText(String.valueOf(state.getScore()));
        correctAnswersLabel.setText(state.getCorrectAnswers() + " / " + state.getTotalQuestions());
        statusLabel.setText("Completed");

        // Save to cache (properties file)
        org.example.pytales.services.SaveService.saveGame();
        
        // Save to Database
        org.example.pytales.services.DatabaseService.saveResult("Game Session", state.getScore());
    }

    @FXML
    public void onBackToMenuClick() {
        GameState.getInstance().reset();
        SceneManager.switchScene("main_menu.fxml");
    }
}
