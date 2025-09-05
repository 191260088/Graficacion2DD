package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.transform.Affine;

public class TextoController {
    @FXML
    private Canvas canvas;

    private Affine transformacion = new Affine();

    // Variables de transformación
    private double escala = 1.0;
    private double angulo = 0;
    private double traslacionX = 0, traslacionY = 0;
    private double sesgadoX = 0, sesgadoY = 0;
    private String mensaje = "";
    private long tiempoMensaje = 0;

    private final String textoAyuda = "Teclas: E (Escalado), R (Rotación), T (Traslación), S (Sesgado), Z (Restaurar) | Scroll (Zoom)";
    private final String textoPrincipal = "Graficación 2D con Transformaciones";

    public void initialize() {
        // Manejo de eventos
        canvas.setOnKeyPressed(this::onKeyPressed);
        canvas.setOnScroll(this::onScroll);

        // Dibujar inicialmente
        drawText(canvas.getGraphicsContext2D());
    }

    @FXML
    private void onejecutar6() {
        // Acción que se ejecuta al hacer clic en el botón "Ejecutar Transformación"
        escala += 0.1;
        angulo += 10;
        traslacionX += 10;
        traslacionY += 5;
        sesgadoX += 0.1;
        sesgadoY += 0.1;

        mostrarMensaje("Transformaciones ejecutadas");

        // Redibujar
        canvas.getGraphicsContext2D().clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        drawText(canvas.getGraphicsContext2D());
    }

    private void onKeyPressed(KeyEvent event) {
        switch (event.getText().toLowerCase()) {
            case "e" -> { escala += 0.1; mostrarMensaje("Escalado"); }
            case "r" -> { angulo += 10; mostrarMensaje("Rotación"); }
            case "t" -> { traslacionX += 10; traslacionY += 5; mostrarMensaje("Traslación"); }
            case "s" -> { sesgadoX += 0.1; sesgadoY += 0.1; mostrarMensaje("Sesgado"); }
            case "z" -> { resetTransformaciones(); mostrarMensaje("Restaurado"); }
        }
        drawText(canvas.getGraphicsContext2D());
    }

    private void onScroll(ScrollEvent event) {
        double delta = event.getDeltaY();
        escala += (delta < 0) ? 0.1 : -0.1;
        mostrarMensaje("Zoom");
        drawText(canvas.getGraphicsContext2D());
    }

    private void resetTransformaciones() {
        escala = 1.0;
        angulo = 0;
        traslacionX = traslacionY = 0;
        sesgadoX = sesgadoY = 0;
    }

    private void mostrarMensaje(String texto) {
        mensaje = texto;
        tiempoMensaje = System.currentTimeMillis();
    }

    private void drawText(GraphicsContext gc) {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Aplicar transformaciones
        transformacion.setToIdentity();
        transformacion.appendTranslation(canvas.getWidth() / 2 + traslacionX, canvas.getHeight() / 2 + traslacionY);
        transformacion.appendRotation(angulo);
        transformacion.appendScale(escala, escala);
        transformacion.appendShear(sesgadoX, sesgadoY);

        gc.setTransform(transformacion);

        // Dibujar el texto principal transformado
        gc.setFill(Color.DARKBLUE);
        gc.setFont(new Font("Verdana", 28));
        gc.fillText(textoPrincipal, -150, 0); // centrado aprox.

        // Mostrar mensaje por 2 segundos
        if (!mensaje.isEmpty() && System.currentTimeMillis() - tiempoMensaje < 2000) {
            gc.setFill(Color.RED);
            gc.setFont(new Font("Arial", 18));
            gc.fillText(mensaje, -50, -50);
        }

        // Resetear transformaciones para el texto de ayuda
        gc.setTransform(new Affine());
        dibujarTextoAyuda(gc);
    }

    private void dibujarTextoAyuda(GraphicsContext gc) {
        gc.setFill(new Color(0, 0, 0, 0.6));
        gc.fillRoundRect(10, canvas.getHeight() - 40, canvas.getWidth() - 20, 30, 15, 15);

        gc.setFill(new Color(1, 1, 1, 0.9));
        gc.setFont(new Font("Roboto", 14));
        gc.fillText(textoAyuda, 20, canvas.getHeight() - 20);
    }
}