package org.example.pytales.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.example.pytales.SceneManager;
import org.example.pytales.models.DialogueLine;

import java.util.ArrayList;
import java.util.List;

public class DialogueController {

    @FXML
    private ImageView portraitImageView;
    @FXML
    private Label nameLabel;
    @FXML
    private TextArea dialogueTextArea;

    private List<DialogueLine> dialogueList;
    private int currentIndex = 0;

    @FXML
    public void initialize() {
        loadDialogue();
        showDialogue();
    }

    private void loadDialogue() {
        dialogueList = new ArrayList<>();
        dialogueList.add(new DialogueLine("NumPy", "Welcome to PyVerse.", "/images/numpy_portrait.png"));
        dialogueList.add(new DialogueLine("NumPy", "Arrays are more efficient than standard lists.", "/images/numpy_portrait.png"));
    }

    private void showDialogue() {
        if (currentIndex < dialogueList.size()) {
            DialogueLine currentLine = dialogueList.get(currentIndex);
            nameLabel.setText(currentLine.getCharacterName());
            dialogueTextArea.setText(currentLine.getText());
            
            // Note: In a real scenario, we'd check if the resource exists
            try {
                String path = currentLine.getPortraitPath();
                if (getClass().getResource(path) != null) {
                    portraitImageView.setImage(new Image(getClass().getResourceAsStream(path)));
                }
            } catch (Exception e) {
                System.err.println("Could not load portrait: " + currentLine.getPortraitPath());
            }
        }
    }

    @FXML
    public void onNextClick() {
        currentIndex++;
        if (currentIndex < dialogueList.size()) {
            showDialogue();
        } else {
            SceneManager.switchScene("question_scene.fxml");
        }
    }
}
