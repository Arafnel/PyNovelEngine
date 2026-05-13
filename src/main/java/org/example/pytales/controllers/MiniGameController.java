package org.example.pytales.controllers;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import org.example.pytales.GameState;
import org.example.pytales.SceneManager;
import org.example.pytales.models.DialogueLine;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MiniGameController {

    @FXML
    private AnchorPane gamePane;
    
    @FXML
    private ImageView backgroundImageView;

    private ImageView player;
    private List<ImageView> projectiles = new ArrayList<>();
    private AnimationTimer gameLoop;
    private boolean moveLeft, moveRight, moveUp, moveDown;
    private Random random = new Random();
    private long lastProjectileTime = 0;

    @FXML
    public void initialize() {
        GameState.getInstance().setCurrentStage(2);
        
        String currentCharacter = GameState.getInstance().getCurrentCharacter();
        String bgFileName = currentCharacter.toLowerCase().replace("-", "_") + "_stage.png";
        
        // Special case for Scikit-learn -> sklearn_stage.png
        if ("scikit_learn".equals(bgFileName.replace("_stage.png", ""))) {
            bgFileName = "sklearn_stage.png";
        }
        
        String path = "/images/backgrounds/" + bgFileName;
        try {
            backgroundImageView.setImage(new Image(getClass().getResourceAsStream(path)));
        } catch (Exception e) {
            System.err.println("Could not load background: " + path);
        }

        Image playerImage = new Image(getClass().getResourceAsStream("/images/minigame/main_character.png"));
        player = new ImageView(playerImage);
        player.setFitWidth(500);
        player.setFitHeight(500);
        player.setPreserveRatio(true);
        player.setLayoutX(390);
        player.setLayoutY(300);
        gamePane.getChildren().add(player);

        gamePane.setFocusTraversable(true);
        
        // Auto-save progress at the start of minigame
        org.example.pytales.services.SaveService.saveGame();

        // Use Scene for key events to avoid focus issues
        gamePane.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setOnKeyPressed(e -> {
                    if (e.getCode() == KeyCode.LEFT || e.getCode() == KeyCode.A) moveLeft = true;
                    if (e.getCode() == KeyCode.RIGHT || e.getCode() == KeyCode.D) moveRight = true;
                    if (e.getCode() == KeyCode.UP || e.getCode() == KeyCode.W) moveUp = true;
                    if (e.getCode() == KeyCode.DOWN || e.getCode() == KeyCode.S) moveDown = true;
                });
                newScene.setOnKeyReleased(e -> {
                    if (e.getCode() == KeyCode.LEFT || e.getCode() == KeyCode.A) moveLeft = false;
                    if (e.getCode() == KeyCode.RIGHT || e.getCode() == KeyCode.D) moveRight = false;
                    if (e.getCode() == KeyCode.UP || e.getCode() == KeyCode.W) moveUp = false;
                    if (e.getCode() == KeyCode.DOWN || e.getCode() == KeyCode.S) moveDown = false;
                });
            }
        });

        gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update(now);
            }
        };
        gameLoop.start();
    }

    private void update(long now) {
        // Difficulty adjustments
        long spawnInterval = (long) (1_000_000_000 / (2 * 1.75)); // Default: 2 * 1.75 per second
        double speed = 4;
        
        if ("Hard".equals(GameState.getInstance().getDifficulty())) {
            spawnInterval = (long) (1_000_000_000 / (4 * 1.75)); // 4 * 1.75 per second
            speed = 6;
        }

        // Player movement
        if (moveLeft && player.getLayoutX() > 0) {
            player.setLayoutX(player.getLayoutX() - 5);
        }
        if (moveRight && player.getLayoutX() < gamePane.getWidth() - player.getBoundsInLocal().getWidth()) {
            player.setLayoutX(player.getLayoutX() + 5);
        }
        if (moveUp && player.getLayoutY() > 0) {
            player.setLayoutY(player.getLayoutY() - 5);
        }
        if (moveDown && player.getLayoutY() < gamePane.getHeight() - player.getBoundsInLocal().getHeight()) {
            player.setLayoutY(player.getLayoutY() + 5);
        }

        // Projectile spawning
        if (now - lastProjectileTime > spawnInterval) {
            spawnProjectile();
            lastProjectileTime = now;
        }

        // Projectile movement and collision
        List<ImageView> toRemove = new ArrayList<>();
        
        // Custom hitbox for player (visual size 500x500, hitbox size 50x50)
        // Center the 50x50 hitbox inside the 500x500 image: offset = (500 - 50) / 2 = 225
        Rectangle playerHitbox = new Rectangle(
            player.getLayoutX() + 225,
            player.getLayoutY() + 225,
            50,
            50
        );

        for (ImageView p : projectiles) {
            applyMovementPattern(p, speed);

            // Custom hitbox for projectile (visual size 80x80, hitbox size 10x10)
            // Center the 10x10 hitbox inside the 80x80 image: offset = (80 - 10) / 2 = 35
            Rectangle projectileHitbox = new Rectangle(
                p.getLayoutX() + 35,
                p.getLayoutY() + 35,
                10,
                10
            );

            if (projectileHitbox.getBoundsInParent().intersects(playerHitbox.getBoundsInParent())) {
                gameOver(false);
            }

            if (p.getLayoutY() > gamePane.getHeight() || p.getLayoutX() < 0 || p.getLayoutX() > gamePane.getWidth()) {
                toRemove.add(p);
            }
        }

        projectiles.removeAll(toRemove);
        gamePane.getChildren().removeAll(toRemove);
        
        // Simple win condition: survive for some time or score
        if (GameState.getInstance().getScore() % 50 > 40) { // Check if we should end
             // logic for ending a stage could be based on score threshold per character
        }
        
        // Win after surviving some time (based on character difficulty)
        int winThreshold = (int) (30 * 1.75); // Default (approx 52)
        if ("Hard".equals(GameState.getInstance().getDifficulty())) {
            winThreshold = (int) (50 * 1.75); // (approx 87)
        }

        if (projectilesSpawned >= winThreshold) {
            gameOver(true);
        }
    }

    private int projectilesSpawned = 0;

    private void applyMovementPattern(ImageView p, double speed) {
        String character = GameState.getInstance().getCurrentCharacter();
        switch (character) {
            case "Pandas":
                // Table-like movement (strict columns?)
                p.setLayoutY(p.getLayoutY() + speed);
                break;
            case "Matplotlib":
                // Sine wave movement
                p.setLayoutY(p.getLayoutY() + speed);
                p.setLayoutX(p.getLayoutX() + Math.sin(p.getLayoutY() / 20) * 3);
                break;
            case "Scikit-learn":
                // Tracking (simplified)
                p.setLayoutY(p.getLayoutY() + speed);
                if (p.getLayoutX() < player.getLayoutX() + player.getBoundsInLocal().getWidth()/2) {
                    p.setLayoutX(p.getLayoutX() + 1);
                } else {
                    p.setLayoutX(p.getLayoutX() - 1);
                }
                break;
            default: // NumPy
                p.setLayoutY(p.getLayoutY() + speed);
                break;
        }
    }

    private void spawnProjectile() {
        Image bulletImage = new Image(getClass().getResourceAsStream("/images/minigame/bullet.png"));
        ImageView p = new ImageView(bulletImage);
        p.setFitWidth(80);
        p.setFitHeight(80);
        p.setPreserveRatio(true);
        p.setLayoutX(random.nextInt((int) Math.max(1, 1280 - 80)));
        p.setLayoutY(0);
        projectiles.add(p);
        gamePane.getChildren().add(p);
        GameState.getInstance().addScore(1);
        projectilesSpawned++;
    }

    private void gameOver(boolean win) {
        gameLoop.stop();
        GameState.getInstance().setLastMinigameWon(win);
        if (win) {
            GameState.getInstance().nextCharacter();
            if ("Finished".equals(GameState.getInstance().getCurrentCharacter())) {
                SceneManager.switchScene("result_scene.fxml");
            } else {
                SceneManager.switchScene("dialogue_scene.fxml");
            }
        } else {
            // Retry current character dialogue
            SceneManager.switchScene("dialogue_scene.fxml");
        }
    }
}
