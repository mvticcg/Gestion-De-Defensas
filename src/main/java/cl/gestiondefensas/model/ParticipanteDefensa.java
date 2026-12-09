package cl.gestiondefensas.model;

public class ParticipanteDefensa {
    private String nombre;
    private String rut;
    private RolExposicion rol;

    public ParticipanteDefensa(String nombre, String rut, RolExposicion rol) {
        this.nombre = nombre;
        this.rut = rut;
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public RolExposicion getRol() {
        return rol;
    }

    public void setRol(RolExposicion rol) {
        this.rol = rol;
    }
}