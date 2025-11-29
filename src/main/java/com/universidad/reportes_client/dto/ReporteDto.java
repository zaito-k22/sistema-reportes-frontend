package com.universidad.reportes_client.dto;

import java.time.LocalDateTime;

public class ReporteDto {
    private Integer id;
    private String descripcion;
    private LocalDateTime fecha;
    private Boolean anonimo;
    private Integer usuarioId;
    private String usuarioNombre;
    private Integer ubicacionId;
    private String campus;
    private Integer estadoId;
    private String estadoNombre;
    private Integer prioridadId;
    private String prioridadNombre;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public Boolean getAnonimo() { return anonimo; }
    public void setAnonimo(Boolean anonimo) { this.anonimo = anonimo; }
    public Integer getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Integer usuarioId) { this.usuarioId = usuarioId; }
    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }
    public Integer getUbicacionId() { return ubicacionId; }
    public void setUbicacionId(Integer ubicacionId) { this.ubicacionId = ubicacionId; }
    public String getCampus() { return campus; }
    public void setCampus(String campus) { this.campus = campus; }
    public Integer getEstadoId() { return estadoId; }
    public void setEstadoId(Integer estadoId) { this.estadoId = estadoId; }
    public String getEstadoNombre() { return estadoNombre; }
    public void setEstadoNombre(String estadoNombre) { this.estadoNombre = estadoNombre; }
    public Integer getPrioridadId() { return prioridadId; }
    public void setPrioridadId(Integer prioridadId) { this.prioridadId = prioridadId; }
    public String getPrioridadNombre() { return prioridadNombre; }
    public void setPrioridadNombre(String prioridadNombre) { this.prioridadNombre = prioridadNombre; }
}

