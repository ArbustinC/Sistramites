package model;

import java.time.LocalDateTime;

public class Cita {
    private String folioCita;
    private LocalDateTime fechaHora;
    private String moduloAtencion;
    private String estadoCita;

    public Cita() {
    }

    public Cita(String folioCita, LocalDateTime fechaHora, String moduloAtencion) {
        this.folioCita = folioCita;
        this.fechaHora = fechaHora;
        this.moduloAtencion = moduloAtencion;
        this.estadoCita = "AGENDADA";
    }

    public void confirmar() {
        this.estadoCita = "CONFIRMADA";
    }

    public void reprogramar(LocalDateTime nuevaFechaHora) {
        this.fechaHora = nuevaFechaHora;
        this.estadoCita = "REPROGRAMADA";
    }

    public void cancelar() {
        this.estadoCita = "CANCELADA";
    }

    public String getFolioCita() {
        return folioCita;
    }

    public void setFolioCita(String folioCita) {
        this.folioCita = folioCita;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getModuloAtencion() {
        return moduloAtencion;
    }

    public void setModuloAtencion(String moduloAtencion) {
        this.moduloAtencion = moduloAtencion;
    }

    public String getEstadoCita() {
        return estadoCita;
    }
}
