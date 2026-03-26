package com.amlo.tracking.model;

import java.time.LocalDateTime;

public class Historial {
    private String estado;
    private String ubicacion;
    private LocalDateTime fechaHora;
    private String nota;

    public Historial() {}

    public Historial(String estado, String ubicacion, LocalDateTime fechaHora) {
        this.estado = estado;
        this.ubicacion = ubicacion;
        this.fechaHora = fechaHora;
    }

    public Historial(String estado, String ubicacion, LocalDateTime fechaHora, String nota) {
        this.estado = estado;
        this.ubicacion = ubicacion;
        this.fechaHora = fechaHora;
        this.nota = nota;
    }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public String getNota() { return nota; }
    public void setNota(String nota) { this.nota = nota; }
}
