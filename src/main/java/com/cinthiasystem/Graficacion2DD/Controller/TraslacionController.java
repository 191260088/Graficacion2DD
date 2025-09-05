package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.TextArea;
import javafx.scene.paint.Color;

/**
 * Controlador para manejar la traslación de un cuadrado en JavaFX.
 */
public class TraslacionController {
    @FXML
    private TextArea textArea;

    @FXML
    private Canvas canvas;

    private double x = 100, y = 100; // Posición inicial del cuadrado
    private static final double SIZE = 50; // Tamaño del cuadrado

    @FXML
    public void initialize() {
        drawSquare(); // Dibujar el cuadrado al inicio
    }

    @FXML
    void onejecutar2() {
        moverCuadrado();
    }

    private void moverCuadrado() {
        x += 50; // Mueve el cuadrado a la derecha (puedes cambiar a -= para la izquierda)
        drawSquare();
    }

    private void drawSquare() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight()); // Limpiar el canvas

        gc.setFill(Color.BLUEVIOLET);
        gc.fillRect(x - SIZE / 2, y - SIZE / 2, SIZE, SIZE); // Dibujar cuadrado centrado en (x, y)
    }
}