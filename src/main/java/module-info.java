module cl.gestiondefensas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.gestiondefensas.model to javafx.fxml;
    opens cl.gestiondefensas.controller to javafx.fxml;

    exports cl.gestiondefensas.model;
    exports cl.gestiondefensas.dao;
    exports cl.gestiondefensas.controller;
    exports cl.gestiondefensas;
    opens cl.gestiondefensas to javafx.fxml;
}