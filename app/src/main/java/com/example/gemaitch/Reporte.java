package com.example.gemaitch;

public class Reporte {
    private String id;
    private String tipoReporte; // "AULA" o "TEAMS"
    private String titulo;
    private String ubicacionOInfo;
    private String descripcion;
    private String fecha;
    private String estado; // "Pendiente" o "Atendido"
    private long timestamp;

    public Reporte() {
    }

    public Reporte(String id, String tipoReporte, String titulo, String ubicacionOInfo, String descripcion, String fecha, String estado, long timestamp) {
        this.id = id;
        this.tipoReporte = tipoReporte;
        this.titulo = titulo;
        this.ubicacionOInfo = ubicacionOInfo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.estado = estado;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getUbicacionOInfo() {
        return ubicacionOInfo;
    }

    public void setUbicacionOInfo(String ubicacionOInfo) {
        this.ubicacionOInfo = ubicacionOInfo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
