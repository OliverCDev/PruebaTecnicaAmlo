package com.amlo.tracking.model;

import java.util.List;

public class Guia {
    private String guia;
    private String estadoActual;
    private String ubicacionActual;
    private List<Historial> historial;

    public Guia() {}

    public Guia(String guia, String estadoActual, String ubicacionActual, List<Historial> historial) {
        this.guia = guia;
        this.estadoActual = estadoActual;
        this.ubicacionActual = ubicacionActual;
        this.historial = historial;
    }

    public String getGuia() { return guia; }
    public void setGuia(String guia) { this.guia = guia; }
    public String getEstadoActual() { return estadoActual; }
    public void setEstadoActual(String estadoActual) { this.estadoActual = estadoActual; }
    public String getUbicacionActual() { return ubicacionActual; }
    public void setUbicacionActual(String ubicacionActual) { this.ubicacionActual = ubicacionActual; }
    public List<Historial> getHistorial() { return historial; }
    public void setHistorial(List<Historial> historial) { this.historial = historial; }
}
