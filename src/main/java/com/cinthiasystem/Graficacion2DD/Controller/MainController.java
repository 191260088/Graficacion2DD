package com.cinthiasystem.Graficacion2DD.Controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    Stage stage = new Stage();

    @FXML
    protected void  ontransformacion() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/cinthiasystem/Graficacion2DD/matricial-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Escena 1!");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
   protected void ontraslacion() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/cinthiasystem/Graficacion2DD/traslacion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Escena 2!");
        stage.setScene(scene);
        stage.show();

    }
    @FXML
    protected void onescalamiento() throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/cinthiasystem/Graficacion2DD/escalamiento-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Escena 3!");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onrotacion() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/cinthiasystem/Graficacion2DD/rotacion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Escena 4!");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onsesgado() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/cinthiasystem/Graficacion2DD/sesgado-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Escena 5!");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    void onfractales() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/cinthiasystem/Graficacion2DD/fractales-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Escena 5!");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    void onbezier() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/cinthiasystem/Graficacion2DD/curvabezier-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Curva de Bézier");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    void oncargar() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/cinthiasystem/Graficacion2DD/texto-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Cargar Imagen");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    void ontrazo() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/cinthiasystem/Graficacion2DD/Bspliner-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Cargar Imagen");
        stage.setScene(scene);
        stage.show();
    }
}
