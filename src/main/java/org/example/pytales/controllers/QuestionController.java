package org.example.pytales.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.pytales.GameState;
import org.example.pytales.SceneManager;
import org.example.pytales.models.Question;

import java.util.Arrays;

public class QuestionController {

    @FXML
    private Label questionLabel;
    @FXML
    private VBox optionsVBox;
    @FXML
    private Label feedbackLabel;

    private Question currentQuestion;

    @FXML
    public void initialize() {
        // Simple example question
        currentQuestion = new Question(
                "Which Python library is famous for N-dimensional arrays?",
                Arrays.asList("Pandas", "NumPy", "Matplotlib", "Scikit-learn"),
                1
        );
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
        } else {
            feedbackLabel.setText("Incorrect. The correct answer was: " + 
                    currentQuestion.getOptions().get(currentQuestion.getCorrectOptionIndex()));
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
