module com.cinthiasystem.Graficacion2DD {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.cinthiasystem.Graficacion2DD to javafx.fxml;
    exports com.cinthiasystem.Graficacion2DD;
    exports com.cinthiasystem.Graficacion2DD.Controller;
    opens com.cinthiasystem.Graficacion2DD.Controller to javafx.fxml;
}