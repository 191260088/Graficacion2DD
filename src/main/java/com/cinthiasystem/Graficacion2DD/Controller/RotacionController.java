package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;

public class RotacionController {

    @FXML
    private Canvas canvas;

    @FXML
    private Button btnRotar;

    private double angle = 0;  // Ángulo de rotación en grados
    private GraphicsContext gc;

    @FXML
    public void initialize() {
        System.out.println("Inicializando RotacionController...");

        if (canvas == null) {
            System.out.println("⚠ Error: canvas es null. Verifica que el FXML está correctamente enlazado.");
            return;
        }

        gc = canvas.getGraphicsContext2D();
        dibujarTriangulo();
    }

    private void dibujarTriangulo() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        double size = 60;  // Tamaño del triángulo
        double orbitRadius = 100;
        double centerX = canvas.getWidth() / 2;
        double centerY = canvas.getHeight() / 2 - 50;

        // Centro del triángulo en órbita
        double triX = centerX + orbitRadius * Math.cos(Math.toRadians(angle));
        double triY = centerY + orbitRadius * Math.sin(Math.toRadians(angle));

        // Calcular los vértices del triángulo rotado
        double[] xPoints = new double[3];
        double[] yPoints = new double[3];

        for (int i = 0; i < 3; i++) {
            double a = Math.toRadians(angle + i * 120); // 120° entre vértices
            xPoints[i] = triX + size * Math.cos(a);
            yPoints[i] = triY + size * Math.sin(a);
        }

        gc.setFill(Color.DARKORANGE);
        gc.fillPolygon(xPoints, yPoints, 3);
    }

    @FXML
    void onejecutar4() {
        angle += 15;
        if (angle >= 360) {
            angle = 0;
        }

        dibujarTriangulo();
    }
}