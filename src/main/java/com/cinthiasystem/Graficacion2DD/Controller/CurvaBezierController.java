package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class CurvaBezierController {

    public Button btn_agregar;
    @FXML
    private TextField fancho;
    @FXML
    private TextField falto;
    @FXML
    private TextField fescala;
    @FXML
    private TextField pt;
    @FXML
    private TextField tf_punto;
    @FXML
    private Canvas canvas;

    private final ArrayList<Double> px = new ArrayList<>();
    private final ArrayList<Double> py = new ArrayList<>();

    @FXML
    private void clic_crear() {
        if (px.size() < 2) {
            mostrarAlerta("Se requieren al menos 2 puntos de anclaje", Alert.AlertType.WARNING);
        } else {
            int ancho = Integer.parseInt(fancho.getText());
            int alto = Integer.parseInt(falto.getText());
            int escala = Integer.parseInt(fescala.getText());
            double parametro_t = Double.parseDouble(pt.getText());

            dibujarCurvaBezier(ancho, alto, escala, parametro_t);
        }
    }

    @FXML
    private void clic_agregar() {
        String entrada = tf_punto.getText().trim();
        if (entrada.matches("([0-9]+[.]?[0-9]?),([0-9]+[.]?[0-9]?)")) {
            tf_punto.clear();
            String[] coordenadas = entrada.split(",");
            px.add(Double.parseDouble(coordenadas[0]));
            py.add(Double.parseDouble(coordenadas[1]));
        } else {
            mostrarAlerta("Ingresa coordenadas válidas (X,Y)", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void clic_eliminar() {
        if (!px.isEmpty()) {
            px.remove(px.size() - 1);
            py.remove(py.size() - 1);
        } else {
            mostrarAlerta("No hay puntos para eliminar", Alert.AlertType.WARNING);
        }
    }

    @FXML
    private void clic_limpiar() {
        px.clear();
        py.clear();
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    private void dibujarCurvaBezier(int ancho, int alto, int escala, double parametro_t) {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Dibujar la cuadrícula
        gc.setStroke(Color.LIGHTGRAY);
        for (int i = escala; i <= ancho * escala; i += escala) {
            gc.strokeLine(i, 0, i, alto * escala);
        }
        for (int i = escala; i <= alto * escala; i += escala) {
            gc.strokeLine(0, i, ancho * escala, i);
        }

        // Dibujar líneas de control
        gc.setStroke(Color.GRAY);
        for (int i = 0; i < px.size() - 1; i++) {
            double x1 = px.get(i) * escala;
            double y1 = alto * escala - py.get(i) * escala;
            double x2 = px.get(i + 1) * escala;
            double y2 = alto * escala - py.get(i + 1) * escala;
            gc.strokeLine(x1, y1, x2, y2);
        }

        // Dibujar puntos de control
        gc.setFill(Color.BLUE);
        for (int i = 0; i < px.size(); i++) {
            double x = px.get(i) * escala;
            double y = alto * escala - py.get(i) * escala;
            gc.fillOval(x - 5, y - 5, 10, 10);
            gc.fillText("P" + i, x + 5, y - 5);
        }

        // Dibujar la curva de Bézier
        gc.setStroke(Color.RED);
        double prevX = funcionParametrica(px, 0) * escala;
        double prevY = alto * escala - funcionParametrica(py, 0) * escala;

        // Recorrido más suave: pasos pequeños
        for (double t = parametro_t; t <= 1; t += parametro_t) {
            double x = funcionParametrica(px, t) * escala;
            double y = alto * escala - funcionParametrica(py, t) * escala;
            gc.strokeLine(prevX, prevY, x, y);
            prevX = x;
            prevY = y;
        }
    }

    private double funcionParametrica(ArrayList<Double> puntos, double t) {
        double result = 0;
        for (int i = 0; i < puntos.size(); i++) {
            result += puntos.get(i) * combinaciones(puntos.size() - 1, i)
                    * Math.pow(t, i) * Math.pow((1 - t), (puntos.size() - 1 - i));
        }
        return result;
    }

    private int factorial(int numero) {
        if (numero > 1) {
            return numero * factorial(numero - 1);
        } else {
            return 1;
        }
    }

    private int combinaciones(int n, int m) {
        return factorial(n) / (factorial(m) * factorial(n - m));
    }

    private void mostrarAlerta(String mensaje, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setContentText(mensaje);
        alert.show();
    }
}