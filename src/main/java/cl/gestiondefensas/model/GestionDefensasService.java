package cl.gestiondefensas.model;

import cl.gestiondefensas.dao.DefensaDao;
import cl.gestiondefensas.dao.OracleDefensaDao;

import java.util.List;
import java.util.Objects;

public class GestionDefensasService {

    private final DefensaDao defensaDao;

    public GestionDefensasService() {
        this(new OracleDefensaDao());
    }

    public GestionDefensasService(DefensaDao defensaDao) {
        this.defensaDao = Objects.requireNonNull(defensaDao, "El DAO no puede ser nulo");
    }

    public void registrarDefensa(DefensaProyecto defensa) {
        validarDefensa(defensa);
        defensaDao.insertar(defensa);
    }

    public void actualizarDefensa(DefensaProyecto defensa) {
        validarDefensa(defensa);
        if (defensa.getId() <= 0) {
            throw new IllegalArgumentException("El ID de la defensa debe ser mayor que cero para actualizar.");
        }
        defensaDao.actualizar(defensa);
    }

    public void eliminarDefensa(int idDefensa) {
        if (idDefensa <= 0) {
            throw new IllegalArgumentException("El ID de la defensa debe ser mayor que cero.");
        }
        defensaDao.eliminar(idDefensa);
    }

    public List<DefensaProyecto> listarDefensas() {
        return defensaDao.listarTodas();
    }

    public List<DefensaProyecto> filtrarPorSemestre(Semestre semestre) {
        if (semestre == null) {
            return listarDefensas();
        }
        return defensaDao.buscarPorSemestre(semestre);
    }

    private void validarDefensa(DefensaProyecto defensa) {
        if (defensa == null) {
            throw new IllegalArgumentException("La defensa no puede ser nula.");
        }
        if (defensa.getTituloProyecto() == null || defensa.getTituloProyecto().isBlank()) {
            throw new IllegalArgumentException("El título del proyecto es obligatorio.");
        }
        if (defensa.getFechaHora() == null) {
            throw new IllegalArgumentException("La fecha y hora de la defensa es obligatoria.");
        }
        if (defensa.getSemestre() == null) {
            throw new IllegalArgumentException("El semestre es obligatorio.");
        }
    }
}