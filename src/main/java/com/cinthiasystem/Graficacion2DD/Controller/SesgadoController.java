package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;

public class SesgadoController {

    @FXML
    private Canvas canvas;

    @FXML
    private Button btnSesgar;

    private double sesgadoX = 0.0;
    private double sesgadoY = 0.0;
    private GraphicsContext gc;

    @FXML
    public void initialize() {
        System.out.println("Inicializando SesgadoController...");

        if (canvas == null) {
            System.out.println("⚠ Error: canvas es null. Verifica que el FXML está correctamente enlazado.");
            return;
        }

        gc = canvas.getGraphicsContext2D();
        dibujarEstrella();
    }

    private void dibujarEstrella() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Centro de la estrella
        double centerX = 200;
        double centerY = 100;
        double size = 50; // Tamaño (radio exterior) de la estrella

        // Crear los puntos de la estrella
        double[] xPoints = new double[10];
        double[] yPoints = new double[10];

        for (int i = 0; i < 10; i++) {
            double angle = Math.toRadians(i * 36 - 90); // 36° por punto
            double r = (i % 2 == 0) ? size : size / 2.5;
            xPoints[i] = centerX + r * Math.cos(angle);
            yPoints[i] = centerY + r * Math.sin(angle);
        }

        gc.setTransform(1, sesgadoY, sesgadoX, 1, 0, 0); // Aplicar el sesgado
        gc.setFill(Color.AQUA);
        gc.fillPolygon(xPoints, yPoints, 10);
    }

    @FXML
    void onejecutar5() {
        sesgadoX += 0.1;
        sesgadoY += 0.05;

        if (sesgadoX >= 5) sesgadoX = 0.0;
        if (sesgadoY >= 5) sesgadoY = 0.0;

        dibujarEstrella();
    }
}
