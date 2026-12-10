package cl.gestiondefensas.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DefensaProyecto {
    private int id;
    private String tituloProyecto;
    private LocalDateTime fechaHora;
    private Semestre semestre;
    private EstadoDefensa estado;
    private List<ParticipanteDefensa> participantes;

    public DefensaProyecto(String tituloProyecto, LocalDateTime fechaHora, Semestre semestre) {
        this.tituloProyecto = tituloProyecto;
        this.fechaHora = fechaHora;
        this.semestre = semestre;
        this.estado = EstadoDefensa.PROGRAMADA;
        this.participantes = new ArrayList<>();
    }

    public void agregarParticipante(ParticipanteDefensa participante) {
        if (participante != null) {
            participantes.add(participante);
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTituloProyecto() {
        return tituloProyecto;
    }

    public void setTituloProyecto(String tituloProyecto) {
        this.tituloProyecto = tituloProyecto;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public Semestre getSemestre() {
        return semestre;
    }

    public void setSemestre(Semestre semestre) {
        this.semestre = semestre;
    }

    public EstadoDefensa getEstado() {
        return estado;
    }

    public void setEstado(EstadoDefensa estado) {
        this.estado = estado;
    }

    public List<ParticipanteDefensa> getParticipantes() {
        return Collections.unmodifiableList(participantes);
    }
}