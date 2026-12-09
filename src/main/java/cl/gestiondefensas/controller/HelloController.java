package cl.gestiondefensas.controller;

import cl.gestiondefensas.model.DefensaProyecto;
import cl.gestiondefensas.model.GestionDefensasService;
import cl.gestiondefensas.model.Semestre;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.time.LocalDateTime;
import java.util.List;

public class HelloController {

    private final GestionDefensasService service = new GestionDefensasService();

    @FXML
    private TextField txtTitulo;

    @FXML
    private ComboBox<Semestre> cbSemestre;

    @FXML
    private ListView<String> listaDefensas;

    @FXML
    private Label lblEstado;

    @FXML
    public void initialize() {
        cbSemestre.getItems().setAll(Semestre.values());
        cargarDefensas();
    }

    @FXML
    protected void onRegistrarClick() {
        try {
            String titulo = txtTitulo.getText();
            Semestre semestre = cbSemestre.getValue();

            DefensaProyecto defensa = new DefensaProyecto(titulo, LocalDateTime.now(), semestre);
            service.registrarDefensa(defensa);

            txtTitulo.clear();
            cbSemestre.getSelectionModel().clearSelection();
            lblEstado.setText("Defensa guardada en Oracle.");
            cargarDefensas();
        } catch (Exception e) {
            lblEstado.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    protected void onListarClick() {
        cargarDefensas();
    }

    private void cargarDefensas() {
        try {
            List<DefensaProyecto> defensas = service.listarDefensas();
            listaDefensas.getItems().clear();
            for (DefensaProyecto d : defensas) {
                listaDefensas.getItems().add(
                        "#" + d.getId() + " | " + d.getTituloProyecto() + " | " + d.getSemestre()
                );
            }
            lblEstado.setText("Total de defensas cargadas: " + defensas.size());
        } catch (Exception e) {
            lblEstado.setText("Error al consultar Oracle: " + e.getMessage());
        }
    }
}
