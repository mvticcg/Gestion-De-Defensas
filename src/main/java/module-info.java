module cl.gestiondefensas {
    requires javafx.controls;
    requires javafx.fxml;

    opens cl.gestiondefensas to javafx.fxml;
    opens cl.gestiondefensas.model to javafx.fxml;

    exports cl.gestiondefensas;
    exports cl.gestiondefensas.model;
    exports cl.gestiondefensas.dao;
}