package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;

public class EscalamientoController {

    @FXML
    private Canvas canvas;

    @FXML
    private Button btnEscalar;

    private double circleSize = 50.0;      // Tamaño base del círculo fijo
    private double growingCircleSize = 50.0; // Tamaño del círculo que se escala
    private GraphicsContext gc;

    @FXML
    public void initialize() {
        System.out.println("Inicializando EscalamientoController...");

        if (canvas == null) {
            System.out.println("⚠ Error: canvas es null. Verifica que el FXML está correctamente enlazado.");
            return;
        }

        gc = canvas.getGraphicsContext2D();
        dibujarCirculos(circleSize, growingCircleSize);
    }

    // Método para dibujar los dos círculos
    private void dibujarCirculos(double fixedSize, double growingSize) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Círculo azul (fijo)
        dibujarCirculo(150, 100, fixedSize, Color.BLUE);

        // Círculo rojo (en crecimiento)
        dibujarCirculo(350, 100, growingSize, Color.RED);
    }

    // Método reutilizable para dibujar un círculo
    private void dibujarCirculo(double centerX, double centerY, double size, Color color) {
        double x = centerX - size / 2;
        double y = centerY - size / 2;

        gc.setFill(color);
        gc.fillOval(x, y, size, size);
    }

    // Método que escala el círculo rojo
    @FXML
    void onejecutar3() {
        growingCircleSize *= 1.5; // Aumentar tamaño
        dibujarCirculos(circleSize, growingCircleSize);
    }
}