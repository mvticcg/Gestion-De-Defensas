package cl.gestiondefensas.model;

public enum EstadoDefensa {
    PROGRAMADA("Programada"),
    EN_EVALUACION("En evaluación"),
    FINALIZADA("Finalizada");

    private final String etiqueta;

    EstadoDefensa(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public boolean esUltimoEstado() {
        return this == FINALIZADA;
    }

    public boolean puedeAvanzarA(EstadoDefensa siguiente) {
        if (siguiente == null) {
            return false;
        }
        return siguiente.ordinal() == this.ordinal() + 1;
    }

    public EstadoDefensa siguienteEstado() {
        int siguienteIndice = this.ordinal() + 1;
        EstadoDefensa[] estados = values();
        if (siguienteIndice >= estados.length) {
            throw new IllegalStateException("La defensa ya está en el último estado: " + this);
        }
        return estados[siguienteIndice];
    }

    public static EstadoDefensa fromNombre(String valor) {
        if (valor == null || valor.isBlank()) {
            return PROGRAMADA;
        }
        return EstadoDefensa.valueOf(valor.trim().toUpperCase());
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}