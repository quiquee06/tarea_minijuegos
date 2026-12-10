module com.evara.tarea_minijuegos {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.evara.tarea_minijuegos to javafx.fxml;
    exports com.evara.tarea_minijuegos;
}