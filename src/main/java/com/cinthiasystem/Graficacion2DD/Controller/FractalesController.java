package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import java.util.Random;

/**
 * Controlador para manejar la animación de fractales en JavaFX.
 */
public class FractalesController {
    @FXML
    private Canvas canvas;
    @FXML
    private Button startButton;

    private boolean isAnimating = false;
    private double transitionProgress = 0;
    private final Random random = new Random();
    private AnimationTimer timer;

    @FXML
    public void initialize() {
        setupAnimation();
    }

    @FXML
    void onejecutar5() {
        if (!isAnimating) {
            timer.start();
            startButton.setText("Detener Transición");
        } else {
            timer.stop();
            startButton.setText("Iniciar Transición");
        }
        isAnimating = !isAnimating;
    }

    private void setupAnimation() {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                transitionProgress += 0.02;
                if (transitionProgress > 1) {
                    transitionProgress = 1;
                    stop();
                }
                drawFractal();
            }
        };
    }

    private void drawFractal() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        drawTransition(gc, (int) canvas.getWidth() / 2, (int) canvas.getHeight() / 2, 200, 5, transitionProgress);
    }

    private void drawTransition(GraphicsContext gc, int x, int y, int size, int depth, double progress) {
        if (depth == 0 || size < 5) return;

        Color color = Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
        gc.setFill(color);

        if (progress < 0.5) {
            drawTriangle(gc, x, y, size);
        } else {
            drawSquare(gc, x, y, size);
        }

        if (progress >= 0.5) {
            drawTransition(gc, x + size / 2, y, size / 2, depth - 1, progress - 0.5);
            drawTransition(gc, x - size / 2, y, size / 2, depth - 1, progress - 0.5);
            drawTransition(gc, x, y - size / 2, size / 2, depth - 1, progress - 0.5);
        }
    }

    private void drawTriangle(GraphicsContext gc, int x, int y, int size) {
        double[] xPoints = {x, x - size / 2.0, x + size / 2.0};
        double[] yPoints = {y - size, y + size / 2.0, y + size / 2.0};
        gc.fillPolygon(xPoints, yPoints, 3);
    }

    private void drawSquare(GraphicsContext gc, int x, int y, int size) {
        gc.fillRect(x - size / 2.0, y - size / 2.0, size, size);
    }
}