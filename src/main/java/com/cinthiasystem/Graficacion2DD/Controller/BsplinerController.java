package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.geometry.Point2D;
import java.util.ArrayList;

public class BsplinerController {

    @FXML
    private Canvas canvas;

    private ArrayList<Point2D> puntos;
    private GraphicsContext gc;

    @FXML
    public void initialize() {
        puntos = new ArrayList<>();
        gc = canvas.getGraphicsContext2D();
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
    }

    @FXML
    public void onMouseClicked(MouseEvent event) {
        double x = event.getX();
        double y = event.getY();

        puntos.add(new Point2D(x, y));

        // Dibujar la curva si hay al menos 4 puntos (Catmull-Rom necesita 4 puntos)
        if (puntos.size() >= 4) {
            dibujarSpline();
        } else if (puntos.size() > 1) {
            // Si hay menos de 4 puntos, dibujar líneas normales
            Point2D p1 = puntos.get(puntos.size() - 2);
            Point2D p2 = puntos.get(puntos.size() - 1);
            gc.strokeLine(p1.getX(), p1.getY(), p2.getX(), p2.getY());
        }
    }

    private void dibujarSpline() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Dibujar la spline usando segmentos pequeños
        for (int i = 0; i < puntos.size() - 3; i++) {
            Point2D p0 = puntos.get(i);
            Point2D p1 = puntos.get(i + 1);
            Point2D p2 = puntos.get(i + 2);
            Point2D p3 = puntos.get(i + 3);

            // Dibujar puntos interpolados
            for (double t = 0; t < 1; t += 0.01) {
                double x = 0.5 * ((2 * p1.getX()) +
                        (-p0.getX() + p2.getX()) * t +
                        (2 * p0.getX() - 5 * p1.getX() + 4 * p2.getX() - p3.getX()) * t * t +
                        (-p0.getX() + 3 * p1.getX() - 3 * p2.getX() + p3.getX()) * t * t * t);

                double y = 0.5 * ((2 * p1.getY()) +
                        (-p0.getY() + p2.getY()) * t +
                        (2 * p0.getY() - 5 * p1.getY() + 4 * p2.getY() - p3.getY()) * t * t +
                        (-p0.getY() + 3 * p1.getY() - 3 * p2.getY() + p3.getY()) * t * t * t);

                // Conectar los puntos con línea
                if (t > 0) {
                    gc.strokeLine(p1.getX(), p1.getY(), x, y);
                }
                p1 = new Point2D(x, y);
            }
        }
    }

    @FXML
    public void limpiarCanvas(MouseEvent event) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        puntos.clear();
    }
}