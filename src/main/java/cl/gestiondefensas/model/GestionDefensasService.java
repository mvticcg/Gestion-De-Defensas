package cl.gestiondefensas.model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GestionDefensasService {
    private final List<DefensaProyecto> defensas = new ArrayList<>();

    public void registrarDefensa(DefensaProyecto defensa) {
        if (defensa == null) {
            throw new IllegalArgumentException("La defensa no puede ser nula.");
        }
        if (defensa.getTituloProyecto() == null || defensa.getTituloProyecto().isBlank()) {
            throw new IllegalArgumentException("El título del proyecto es obligatorio.");
        }
        defensas.add(defensa);
    }

    public List<DefensaProyecto> listarDefensas() {
        return new ArrayList<>(defensas);
    }

    public List<DefensaProyecto> filtrarPorSemestre(Semestre semestre) {
        if (semestre == null) {
            return listarDefensas();
        }
        return defensas.stream()
                .filter(d -> d.getSemestre() == semestre)
                .collect(Collectors.toList());
    }
}