package org.example.pytales.models;

public class DialogueLine {
    private String characterName;
    private String text;
    private String portraitPath;

    public DialogueLine(String characterName, String text, String portraitPath) {
        this.characterName = characterName;
        this.text = text;
        this.portraitPath = portraitPath;
    }

    public String getCharacterName() {
        return characterName;
    }

    public String getText() {
        return text;
    }

    public String getPortraitPath() {
        return portraitPath;
    }
}
