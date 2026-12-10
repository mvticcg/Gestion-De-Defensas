package cl.gestiondefensas.repository;

import cl.gestiondefensas.dao.DefensaDao;
import cl.gestiondefensas.model.DefensaProyecto;
import cl.gestiondefensas.model.Semestre;

import java.util.List;
import java.util.Objects;

public class DefensaRepository {

    private final DefensaDao defensaDao;

    public DefensaRepository(DefensaDao defensaDao) {
        this.defensaDao = Objects.requireNonNull(defensaDao, "El DAO no puede ser nulo");
    }

    public void insertar(DefensaProyecto defensa) {
        defensaDao.insertar(defensa);
    }

    public void actualizar(DefensaProyecto defensa) {
        defensaDao.actualizar(defensa);
    }

    public void eliminar(int idDefensa) {
        defensaDao.eliminar(idDefensa);
    }

    public List<DefensaProyecto> listarTodas() {
        return defensaDao.listarTodas();
    }

    public List<DefensaProyecto> buscarPorSemestre(Semestre semestre) {
        return defensaDao.buscarPorSemestre(semestre);
    }
}