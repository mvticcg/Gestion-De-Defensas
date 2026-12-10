package cl.gestiondefensas.model;

import cl.gestiondefensas.dao.OracleDefensaDao;
import cl.gestiondefensas.repository.DefensaRepository;

import java.util.List;
import java.util.Objects;

public class GestionDefensasService {

    private final DefensaRepository defensaRepository;

    public GestionDefensasService() {
        this(new DefensaRepository(new OracleDefensaDao()));
    }

    public GestionDefensasService(DefensaRepository defensaRepository) {
        this.defensaRepository = Objects.requireNonNull(defensaRepository, "El repositorio no puede ser nulo");
    }

    public void registrarDefensa(DefensaProyecto defensa) {
        validarDefensa(defensa);
        if (defensa.getEstado() == null) {
            defensa.setEstado(EstadoDefensa.PROGRAMADA);
        }
        defensaRepository.insertar(defensa);
    }

    public void avanzarEstado(DefensaProyecto defensa, EstadoDefensa nuevoEstado) {
        if (defensa == null) {
            throw new IllegalArgumentException("La defensa no puede ser nula.");
        }
        EstadoDefensa actual = defensa.getEstado() != null ? defensa.getEstado() : EstadoDefensa.PROGRAMADA;
        if (!actual.puedeAvanzarA(nuevoEstado)) {
            throw new IllegalStateException(
                    "Solo puede avanzar al siguiente estado (" + actual.siguienteEstado() + ")."
            );
        }
        defensa.setEstado(nuevoEstado);
        defensaRepository.actualizar(defensa);
    }

    public void actualizarDefensa(DefensaProyecto defensa) {
        validarDefensa(defensa);
        if (defensa.getId() <= 0) {
            throw new IllegalArgumentException("El ID de la defensa debe ser mayor que cero para actualizar.");
        }
        if (defensa.getEstado() != null && defensa.getEstado().esUltimoEstado()) {
            throw new IllegalStateException("No se puede editar una defensa en el estado FINALIZADA.");
        }
        defensaRepository.actualizar(defensa);
    }

    public void eliminarDefensa(DefensaProyecto defensa) {
        if (defensa == null || defensa.getId() <= 0) {
            throw new IllegalArgumentException("La defensa o su ID no son válidos.");
        }
        if (defensa.getEstado() != null && defensa.getEstado().esUltimoEstado()) {
            throw new IllegalStateException("No se puede eliminar una defensa en el estado FINALIZADA.");
        }
        defensaRepository.eliminar(defensa.getId());
    }

    public void eliminarDefensa(int idDefensa) {
        if (idDefensa <= 0) {
            throw new IllegalArgumentException("El ID de la defensa debe ser mayor que cero.");
        }
        DefensaProyecto encontrada = listarDefensas().stream()
                .filter(d -> d.getId() == idDefensa)
                .findFirst()
                .orElse(null);
        if (encontrada != null && encontrada.getEstado() != null && encontrada.getEstado().esUltimoEstado()) {
            throw new IllegalStateException("No se puede eliminar una defensa en el estado FINALIZADA.");
        }
        defensaRepository.eliminar(idDefensa);
    }

    public List<DefensaProyecto> listarDefensas() {
        return defensaRepository.listarTodas();
    }

    public List<DefensaProyecto> filtrarPorSemestre(Semestre semestre) {
        if (semestre == null) {
            return listarDefensas();
        }
        return defensaRepository.buscarPorSemestre(semestre);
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