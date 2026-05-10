package org.example.pytales;

public class GameState {
    private static GameState instance;
    
    private String difficulty = "Normal";
    private int score = 0;
    private int correctAnswers = 0;
    private int totalQuestions = 0;
    private boolean lastMinigameWon = false;
    private String currentCharacter = "NumPy";
    private int currentStage = 0; // 0: Dialogue, 1: Question, 2: Minigame

    private final String[] characters = {"NumPy", "Pandas", "Matplotlib", "Scikit-learn"};

    private GameState() {}

    public static GameState getInstance() {
        if (instance == null) {
            instance = new GameState();
        }
        return instance;
    }

    public void reset() {
        difficulty = "Normal";
        score = 0;
        correctAnswers = 0;
        totalQuestions = 0;
        lastMinigameWon = false;
        currentCharacter = "NumPy";
        currentStage = 0;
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

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public void addCorrectAnswer() {
        this.correctAnswers++;
        this.totalQuestions++;
    }

    public void addIncorrectAnswer() {
        this.totalQuestions++;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public boolean isLastMinigameWon() {
        return lastMinigameWon;
    }

    public void setLastMinigameWon(boolean lastMinigameWon) {
        this.lastMinigameWon = lastMinigameWon;
    }

    public String getCurrentCharacter() {
        return currentCharacter;
    }

    public void nextCharacter() {
        for (int i = 0; i < characters.length; i++) {
            if (characters[i].equals(currentCharacter)) {
                if (i + 1 < characters.length) {
                    currentCharacter = characters[i + 1];
                } else {
                    currentCharacter = "Finished";
                }
                break;
            }
        }
    }

    public void setCurrentCharacter(String currentCharacter) {
        this.currentCharacter = currentCharacter;
    }

    public void setCorrectAnswers(int correctAnswers) {
        this.correctAnswers = correctAnswers;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setCurrentStage(int currentStage) {
        this.currentStage = currentStage;
    }
}
