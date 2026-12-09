package cl.gestiondefensas.model;

public enum Semestre {
    OTONO("2026-1"),
    PRIMAVERA("2026-2");

    private final String codigo;

    Semestre(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public static Semestre fromCodigo(String codigo) {
        for (Semestre s : values()) {
            if (s.codigo.equals(codigo)) {
                return s;
            }
        }
        throw new IllegalArgumentException("Código de semestre desconocido: " + codigo);
    }

    @Override
    public String toString() {
        return name() + " (" + codigo + ")";
    }
}