package org.example.pytales.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.pytales.GameState;
import org.example.pytales.SceneManager;
import org.example.pytales.models.DialogueLine;
import org.example.pytales.models.Question;
import org.example.pytales.services.ContentService;

import java.util.Arrays;
import java.util.List;

public class QuestionController {

    @FXML
    private ImageView backgroundImageView;
    @FXML
    private Label questionLabel;
    @FXML
    private VBox optionsVBox;
    @FXML
    private Label feedbackLabel;

    private Question currentQuestion;

    @FXML
    public void initialize() {
        GameState.getInstance().setCurrentStage(1);
        String currentCharacter = GameState.getInstance().getCurrentCharacter();
        currentQuestion = ContentService.getInstance().getQuestion(currentCharacter);
        
        // Set background based on the last dialogue line (which should be happy/neutral)
        List<DialogueLine> dialogue = ContentService.getInstance().getDialogue(currentCharacter);
        if (!dialogue.isEmpty()) {
            String path = dialogue.get(dialogue.size() - 1).getPortraitPath();
            backgroundImageView.setImage(new Image(getClass().getResourceAsStream(path)));
        }
        
        displayQuestion();
    }

    private void displayQuestion() {
        questionLabel.setText(currentQuestion.getQuestionText());
        optionsVBox.getChildren().clear();

        for (int i = 0; i < currentQuestion.getOptions().size(); i++) {
            String optionText = currentQuestion.getOptions().get(i);
            Button optionButton = new Button(optionText);
            optionButton.setPrefWidth(200);
            int finalI = i;
            optionButton.setOnAction(e -> handleAnswer(finalI));
            optionsVBox.getChildren().add(optionButton);
        }
    }

    private void handleAnswer(int index) {
        if (currentQuestion.isCorrect(index)) {
            feedbackLabel.setText("Correct!");
            GameState.getInstance().addScore(10);
            GameState.getInstance().addCorrectAnswer();
            GameState.getInstance().setDifficulty("Normal");
        } else {
            feedbackLabel.setText("Incorrect. The correct answer was: " + 
                    currentQuestion.getOptions().get(currentQuestion.getCorrectOptionIndex()));
            GameState.getInstance().addIncorrectAnswer();
            GameState.getInstance().setDifficulty("Hard");
        }
        
        // Disable buttons after answer
        optionsVBox.getChildren().forEach(node -> node.setDisable(true));
    }

    @FXML
    public void onContinueClick() {
        // Proceed to minigame
        SceneManager.switchScene("minigame_scene.fxml");
    }
}
