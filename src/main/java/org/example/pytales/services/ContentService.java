package org.example.pytales.services;

import org.example.pytales.models.DialogueLine;
import org.example.pytales.models.Question;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ContentService {
    private static ContentService instance;
    private Map<String, List<DialogueLine>> dialogues = new HashMap<>();
    private Map<String, Question> questions = new HashMap<>();

    private ContentService() {
        loadContent();
    }

    public static ContentService getInstance() {
        if (instance == null) {
            instance = new ContentService();
        }
        return instance;
    }

    private void loadContent() {
        // NumPy
        dialogues.put("NumPy", Arrays.asList(
            new DialogueLine("NumPy", "Hello... I am NumPy, the foundation for scientific computing in Python", "/images/backgrounds/numpy_neutral2.png.png"),
            new DialogueLine("NumPy", "I provide powerful N-dimensional array objects and useful linear algebra functions", "/images/backgrounds/numpy_neutral2.png.png"),
            new DialogueLine("NumPy", "Ready for a small test of your knowledge?", "/images/backgrounds/numpy_happy2.png.png")
        ));
        questions.put("NumPy", new Question(
            "Which NumPy function is used to create an array of zeros?",
            Arrays.asList("np.zeros()", "np.nulls()", "np.empty()", "np.fill(0)"),
            0
        ));

        // Pandas
        dialogues.put("Pandas", Arrays.asList(
            new DialogueLine("Pandas", "Hi there! =) I'm Pandas, your go-to tool for data manipulation and analysis", "/images/backgrounds/pandas_neutral2.png.png"),
            new DialogueLine("Pandas", "My DataFrames make handling tabular data a breeze", "/images/backgrounds/pandas_neutral2.png.png"),
            new DialogueLine("Pandas", "Let's see if you know how to handle me!", "/images/backgrounds/pandas_happy2.png.png")
        ));
        questions.put("Pandas", new Question(
            "What is the primary data structure in Pandas for 2D data?",
            Arrays.asList("Series", "Panel", "DataFrame", "DataArray"),
            2
        ));

        // Matplotlib
        dialogues.put("Matplotlib", Arrays.asList(
            new DialogueLine("Matplotlib", "Greetings! c:  I am Matplotlib, the master of visualization", "/images/backgrounds/matplotlib_neutral2.png.png"),
            new DialogueLine("Matplotlib", "I can turn your data into beautiful plots and charts", "/images/backgrounds/matplotlib_neutral2.png.png"),
            new DialogueLine("Matplotlib", "Do you know how to draw with code?", "/images/backgrounds/matplotlib_happy2.png.png")
        ));
        questions.put("Matplotlib", new Question(
            "Which function is used to display a plot in Matplotlib?",
            Arrays.asList("plt.draw()", "plt.show()", "plt.plot()", "plt.display()"),
            1
        ));

        // Scikit-learn
        dialogues.put("Scikit-learn", Arrays.asList(
            new DialogueLine("Scikit-learn", "Hello. I am Scikit-learn, specializing in Machine Learning.", "/images/backgrounds/scikit_learn_neutral2.png.png"),
            new DialogueLine("Scikit-learn", "Classification, regression, clustering... I do it all.", "/images/backgrounds/scikit_learn_neutral2.png.png"),
            new DialogueLine("Scikit-learn", "Are you ready to predict the future?", "/images/backgrounds/scikit_learn_happy2.png.png")
        ));
        questions.put("Scikit-learn", new Question(
            "What method is typically used to train a model in Scikit-learn?",
            Arrays.asList("train()", "learn()", "fit()", "execute()"),
            2
        ));
    }

    public List<DialogueLine> getDialogue(String character) {
        return dialogues.getOrDefault(character, new ArrayList<>());
    }

    public Question getQuestion(String character) {
        return questions.get(character);
    }
}
