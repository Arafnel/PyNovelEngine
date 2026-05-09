package org.example.pytales.controllers;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import org.example.pytales.GameState;
import org.example.pytales.SceneManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MiniGameController {

    @FXML
    private AnchorPane gamePane;

    private Rectangle player;
    private List<Circle> projectiles = new ArrayList<>();
    private AnimationTimer gameLoop;
    private boolean moveLeft, moveRight;
    private Random random = new Random();
    private long lastProjectileTime = 0;

    @FXML
    public void initialize() {
        player = new Rectangle(50, 20, Color.BLUE);
        player.setLayoutX(275);
        player.setLayoutY(350);
        gamePane.getChildren().add(player);

        gamePane.setFocusTraversable(true);
        gamePane.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.LEFT) moveLeft = true;
            if (e.getCode() == KeyCode.RIGHT) moveRight = true;
        });
        gamePane.setOnKeyReleased(e -> {
            if (e.getCode() == KeyCode.LEFT) moveLeft = false;
            if (e.getCode() == KeyCode.RIGHT) moveRight = false;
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
        // Player movement
        if (moveLeft && player.getLayoutX() > 0) {
            player.setLayoutX(player.getLayoutX() - 5);
        }
        if (moveRight && player.getLayoutX() < gamePane.getWidth() - player.getWidth()) {
            player.setLayoutX(player.getLayoutX() + 5);
        }

        // Projectile spawning
        if (now - lastProjectileTime > 1_000_000_000 / 2) { // 2 per second
            spawnProjectile();
            lastProjectileTime = now;
        }

        // Projectile movement and collision
        List<Circle> toRemove = new ArrayList<>();
        for (Circle p : projectiles) {
            p.setLayoutY(p.getLayoutY() + 4);

            if (p.getBoundsInParent().intersects(player.getBoundsInParent())) {
                gameOver(false);
            }

            if (p.getLayoutY() > gamePane.getHeight()) {
                toRemove.add(p);
            }
        }

        projectiles.removeAll(toRemove);
        gamePane.getChildren().removeAll(toRemove);
        
        // Simple win condition: survive for some time or score
        if (GameState.getInstance().getScore() > 100) {
            gameOver(true);
        }
    }

    private void spawnProjectile() {
        Circle p = new Circle(5, Color.RED);
        p.setLayoutX(random.nextInt((int) gamePane.getWidth()));
        p.setLayoutY(0);
        projectiles.add(p);
        gamePane.getChildren().add(p);
        GameState.getInstance().addScore(1);
    }

    private void gameOver(boolean win) {
        gameLoop.stop();
        GameState.getInstance().setLastMinigameWon(win);
        // In a real game, you'd show a result screen. For now, back to main menu.
        SceneManager.switchScene("main_menu.fxml");
    }
}
