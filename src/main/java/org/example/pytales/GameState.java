package org.example.pytales;

public class GameState {
    private static GameState instance;
    
    private String difficulty = "Normal";
    private int score = 0;
    private boolean lastMinigameWon = false;

    private GameState() {}

    public static GameState getInstance() {
        if (instance == null) {
            instance = new GameState();
        }
        return instance;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public boolean isLastMinigameWon() {
        return lastMinigameWon;
    }

    public void setLastMinigameWon(boolean lastMinigameWon) {
        this.lastMinigameWon = lastMinigameWon;
    }
}
