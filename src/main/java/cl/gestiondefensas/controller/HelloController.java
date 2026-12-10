package cl.gestiondefensas.controller;

import cl.gestiondefensas.dao.DefensaDao;
import cl.gestiondefensas.dao.OracleDefensaDao;
import cl.gestiondefensas.model.DefensaProyecto;
import cl.gestiondefensas.model.EstadoDefensa;
import cl.gestiondefensas.model.GestionDefensasService;
import cl.gestiondefensas.model.Semestre;
import cl.gestiondefensas.repository.DefensaRepository;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class HelloController {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private final DefensaDao defensaDao = new OracleDefensaDao();
    private final DefensaRepository defensaRepository = new DefensaRepository(defensaDao);
    private final GestionDefensasService service = new GestionDefensasService(defensaRepository);

    @FXML
    private TextField txtTitulo;

    @FXML
    private ComboBox<Semestre> cbSemestre;

    @FXML
    private ListView<DefensaProyecto> listaDefensas;

    @FXML
    private Button btnAvanzarEstado;

    @FXML
    private Button btnActualizar;

    @FXML
    private Button btnEliminar;

    @FXML
    private Label lblEstado;

    @FXML
    public void initialize() {
        cbSemestre.getItems().setAll(Semestre.values());

        listaDefensas.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(DefensaProyecto item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    String fecha = item.getFechaHora() != null ? item.getFechaHora().format(FORMATO_FECHA) : "-";
                    String estado = item.getEstado() != null ? item.getEstado().name() : EstadoDefensa.PROGRAMADA.name();
                    setText("#" + item.getId() + " | " + item.getTituloProyecto() + " | " + item.getSemestre() + " | " + estado + " | " + fecha);
                }
            }
        });

        listaDefensas.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, seleccionada) -> {
            cargarSeleccionEnFormulario(seleccionada);
            actualizarEstadoBotones(seleccionada);
        });

        actualizarEstadoBotones(null);
        cargarDefensas();
    }

    @FXML
    protected void onRegistrarClick() {
        try {
            String titulo = txtTitulo.getText();
            Semestre semestre = cbSemestre.getValue();

            DefensaProyecto defensa = new DefensaProyecto(titulo, LocalDateTime.now(), semestre);
            service.registrarDefensa(defensa);

            limpiarFormulario();
            lblEstado.setText("Defensa guardada en Oracle con estado PROGRAMADA.");
            cargarDefensas();
        } catch (Exception e) {
            lblEstado.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    protected void onListarClick() {
        cargarDefensas();
    }

    @FXML
    protected void onAvanzarEstadoClick() {
        DefensaProyecto seleccionada = listaDefensas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            lblEstado.setText("Selecciona una defensa de la lista para avanzar su estado.");
            return;
        }

        try {
            EstadoDefensa actual = seleccionada.getEstado() != null ? seleccionada.getEstado() : EstadoDefensa.PROGRAMADA;
            EstadoDefensa siguiente = actual.siguienteEstado();
            service.avanzarEstado(seleccionada, siguiente);

            lblEstado.setText("Estado actualizado a " + siguiente.name() + ".");
            cargarDefensas();
        } catch (Exception e) {
            lblEstado.setText("Error al avanzar estado: " + e.getMessage());
        }
    }

    @FXML
    protected void onActualizarClick() {
        DefensaProyecto seleccionada = listaDefensas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            lblEstado.setText("Selecciona una defensa de la lista para actualizar.");
            return;
        }

        try {
            seleccionada.setTituloProyecto(txtTitulo.getText());
            seleccionada.setSemestre(cbSemestre.getValue());
            service.actualizarDefensa(seleccionada);

            limpiarFormulario();
            lblEstado.setText("Defensa actualizada en Oracle.");
            cargarDefensas();
        } catch (Exception e) {
            lblEstado.setText("Error al actualizar: " + e.getMessage());
        }
    }

    @FXML
    protected void onEliminarClick() {
        DefensaProyecto seleccionada = listaDefensas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            lblEstado.setText("Selecciona una defensa de la lista para eliminar.");
            return;
        }

        try {
            service.eliminarDefensa(seleccionada);
            limpiarFormulario();
            lblEstado.setText("Defensa eliminada de Oracle.");
            cargarDefensas();
        } catch (Exception e) {
            lblEstado.setText("Error al eliminar: " + e.getMessage());
        }
    }

    private void cargarDefensas() {
        try {
            List<DefensaProyecto> defensas = service.listarDefensas();
            listaDefensas.getItems().setAll(defensas);
            actualizarEstadoBotones(listaDefensas.getSelectionModel().getSelectedItem());
            lblEstado.setText("Total de defensas cargadas: " + defensas.size());
        } catch (Exception e) {
            lblEstado.setText("Error al consultar Oracle: " + e.getMessage());
        }
    }

    private void cargarSeleccionEnFormulario(DefensaProyecto seleccionada) {
        if (seleccionada != null) {
            txtTitulo.setText(seleccionada.getTituloProyecto());
            cbSemestre.setValue(seleccionada.getSemestre());
        }
    }

    private void actualizarEstadoBotones(DefensaProyecto seleccionada) {
        if (seleccionada == null) {
            btnAvanzarEstado.setDisable(true);
            btnActualizar.setDisable(true);
            btnEliminar.setDisable(true);
            return;
        }

        EstadoDefensa estado = seleccionada.getEstado() != null ? seleccionada.getEstado() : EstadoDefensa.PROGRAMADA;
        boolean bloqueada = estado.esUltimoEstado();

        btnAvanzarEstado.setDisable(bloqueada);
        btnActualizar.setDisable(bloqueada);
        btnEliminar.setDisable(bloqueada);
    }

    private void limpiarFormulario() {
        txtTitulo.clear();
        cbSemestre.getSelectionModel().clearSelection();
        listaDefensas.getSelectionModel().clearSelection();
        actualizarEstadoBotones(null);
    }
}