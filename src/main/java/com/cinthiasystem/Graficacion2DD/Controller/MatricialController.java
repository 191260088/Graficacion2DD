package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import java.util.Arrays;

public class MatricialController {

    @FXML
    private TextArea textArea;

    @FXML
    void onejecutar1() {
        int N = 4;
        double[][] datos = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };

        Complejo[][] resultado = dft2D(datos, N);

        StringBuilder sb = new StringBuilder();
        sb.append("Matriz Original:\n");
        for (double[] fila : datos) {
            sb.append(Arrays.toString(fila)).append("\n");
        }

        sb.append("\nTransformada 2D (DFT):\n");
        for (Complejo[] fila : resultado) {
            for (Complejo c : fila) {
                sb.append(c).append(" ");
            }
            sb.append("\n");
        }

        textArea.setText(sb.toString());
    }

    private static Complejo[][] dft2D(double[][] datos, int N) {
        Complejo[][] salida = new Complejo[N][N];

        for (int u = 0; u < N; u++) {
            for (int v = 0; v < N; v++) {
                Complejo suma = new Complejo(0, 0);
                for (int x = 0; x < N; x++) {
                    for (int y = 0; y < N; y++) {
                        double angulo = -2 * Math.PI * ((u * x + v * y) / (double) N);
                        Complejo w = new Complejo(Math.cos(angulo), Math.sin(angulo));
                        suma = suma.sumar(w.multiplicar(datos[x][y]));
                    }
                }
                salida[u][v] = suma;
            }
        }
        return salida;
    }

    static class Complejo {
        double real, imaginario;

        public Complejo(double real, double imaginario) {
            this.real = real;
            this.imaginario = imaginario;
        }

        public Complejo sumar(Complejo otro) {
            return new Complejo(this.real + otro.real, this.imaginario + otro.imaginario);
        }

        public Complejo multiplicar(double valor) {
            return new Complejo(this.real * valor, this.imaginario * valor);
        }

        public Complejo multiplicar(Complejo otro) {
            double r = this.real * otro.real - this.imaginario * otro.imaginario;
            double i = this.real * otro.imaginario + this.imaginario * otro.real;
            return new Complejo(r, i);
        }

        @Override
        public String toString() {
            return String.format("(%.2f, %.2f)", real, imaginario);
        }
    }
}
