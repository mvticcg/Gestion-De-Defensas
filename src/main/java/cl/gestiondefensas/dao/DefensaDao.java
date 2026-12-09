package cl.gestiondefensas.dao;

import cl.gestiondefensas.model.DefensaProyecto;
import cl.gestiondefensas.model.Semestre;

import java.util.List;

public interface DefensaDao {
    void insertar(DefensaProyecto defensa);
    void actualizar(DefensaProyecto defensa);
    void eliminar(int idDefensa);
    List<DefensaProyecto> listarTodas();
    List<DefensaProyecto> buscarPorSemestre(Semestre semestre);
}