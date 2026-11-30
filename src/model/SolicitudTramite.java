package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SolicitudTramite {
    private String folioSolicitud;
    private LocalDate fechaCreacion;
    private EstadoTramite estado;
    private String observaciones;

    private Ciudadano ciudadano;
    private TipoTramite tipoTramite;
    private Pago pago;
    private Cita cita;

    private final List<RequisitoCumplido> requisitosCumplidos;
    private final List<Evaluacion> evaluaciones;

    public SolicitudTramite() {
        this.fechaCreacion = LocalDate.now();
        this.estado = EstadoTramite.REGISTRADA;
        this.requisitosCumplidos = new ArrayList<>();
        this.evaluaciones = new ArrayList<>();
    }

    public SolicitudTramite(String folioSolicitud, Ciudadano ciudadano, TipoTramite tipoTramite) {
        this();
        this.folioSolicitud = folioSolicitud;
        this.ciudadano = ciudadano;
        this.tipoTramite = tipoTramite;
        if (ciudadano != null) {
            ciudadano.agregarSolicitud(this);
        }
    }

    public void agregarRequisitoCumplido(RequisitoCumplido rc) {
        if (rc != null) {
            this.requisitosCumplidos.add(rc);
        }
    }

    public void agregarEvaluacion(Evaluacion evaluacion) {
        if (evaluacion != null) {
            this.evaluaciones.add(evaluacion);
        }
    }

    public boolean estanRequisitosCompletos() {
        if (tipoTramite == null) {
            return false;
        }
        for (Requisito req : tipoTramite.getRequisitosObligatorios()) {
            if (!req.isObligatorio()) {
                continue;
            }
            boolean cubierto = requisitosCumplidos.stream()
                    .anyMatch(rc -> rc.isValidado() && req.equals(rc.getRequisito()));
            if (!cubierto) {
                return false;
            }
        }
        return true;
    }

    public void cambiarEstado(EstadoTramite nuevoEstado, String observacion) {
        if (nuevoEstado != null) {
            this.estado = nuevoEstado;
            if (observacion != null && !observacion.isBlank()) {
                this.observaciones = observacion;
            }
        }
    }

    public String getFolioSolicitud() {
        return folioSolicitud;
    }

    public void setFolioSolicitud(String folioSolicitud) {
        this.folioSolicitud = folioSolicitud;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public EstadoTramite getEstado() {
        return estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Ciudadano getCiudadano() {
        return ciudadano;
    }

    public TipoTramite getTipoTramite() {
        return tipoTramite;
    }

    public Pago getPago() {
        return pago;
    }

    public void setPago(Pago pago) {
        this.pago = pago;
    }

    public Cita getCita() {
        return cita;
    }

    public void setCita(Cita cita) {
        this.cita = cita;
    }

    public List<RequisitoCumplido> getRequisitosCumplidos() {
        return Collections.unmodifiableList(requisitosCumplidos);
    }

    public List<Evaluacion> getEvaluaciones() {
        return Collections.unmodifiableList(evaluaciones);
    }
}
