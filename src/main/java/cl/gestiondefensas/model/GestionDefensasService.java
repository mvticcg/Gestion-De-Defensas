package cl.gestiondefensas.model;

import cl.gestiondefensas.dao.DefensaDao;

import java.util.List;

public class GestionDefensasService {
    private final DefensaDao defensaDao;

    public GestionDefensasService(DefensaDao defensaDao) {
        if (defensaDao == null) {
            throw new IllegalArgumentException("El DAO de defensas no puede ser nulo.");
        }
        this.defensaDao = defensaDao;
    }

    public void registrarDefensa(DefensaProyecto defensa) {
        validarDefensa(defensa);
        defensaDao.insertar(defensa);
    }

    public void actualizarDefensa(DefensaProyecto defensa) {
        validarDefensa(defensa);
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
            throw new IllegalArgumentException("La fecha y hora son obligatorias.");
        }
        if (defensa.getSemestre() == null) {
            throw new IllegalArgumentException("El semestre es obligatorio.");
        }
    }
}