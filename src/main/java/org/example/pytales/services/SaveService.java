package org.example.pytales.services;

import org.example.pytales.GameState;

import java.io.*;
import java.util.Properties;

public class SaveService {
    private static final String SAVE_FILE = "savegame.properties";

    public static void saveGame() {
        Properties props = new Properties();
        GameState state = GameState.getInstance();
        props.setProperty("currentCharacter", state.getCurrentCharacter());
        props.setProperty("score", String.valueOf(state.getScore()));
        props.setProperty("correctAnswers", String.valueOf(state.getCorrectAnswers()));
        props.setProperty("totalQuestions", String.valueOf(state.getTotalQuestions()));
        props.setProperty("difficulty", state.getDifficulty());

        try (OutputStream out = new FileOutputStream(SAVE_FILE)) {
            props.store(out, "PyTales Save Game");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadGame() {
        Properties props = new Properties();
        try (InputStream in = new FileInputStream(SAVE_FILE)) {
            props.load(in);
            GameState state = GameState.getInstance();
            state.setCurrentCharacter(props.getProperty("currentCharacter", "NumPy"));
            state.setScore(Integer.parseInt(props.getProperty("score", "0")));
            state.setCorrectAnswers(Integer.parseInt(props.getProperty("correctAnswers", "0")));
            state.setTotalQuestions(Integer.parseInt(props.getProperty("totalQuestions", "0")));
            state.setDifficulty(props.getProperty("difficulty", "Normal"));
        } catch (IOException e) {
            System.out.println("No save file found.");
        }
    }
}
