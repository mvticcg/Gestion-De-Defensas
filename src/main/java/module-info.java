module elpepe.cl.examenfinal {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;

    opens elpepe.cl.examenfinal to javafx.fxml;
    exports elpepe.cl.examenfinal;
}