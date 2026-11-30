package service;

import exception.DatoInvalidoException;
import exception.RequisitoIncompletoException;
import exception.TramiteException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import model.Cita;
import model.Ciudadano;
import model.EstadoTramite;
import model.Evaluacion;
import model.Pago;
import model.RequisitoCumplido;
import model.SolicitudTramite;
import model.TipoTramite;
import pattern.CalculoCostoStrategy;
import utils.ValidadorUtil;

public class GestorTramiteService {

    public Ciudadano registrarCiudadano(int id, String nombre, String apellidos, String correo,
                                          String telefono, String curp, String direccion)
            throws DatoInvalidoException {
        ValidadorUtil.validarTextoNoVacio(nombre, "nombre");
        ValidadorUtil.validarTextoNoVacio(apellidos, "apellidos");
        ValidadorUtil.validarCurp(curp);
        ValidadorUtil.validarCorreo(correo);
        ValidadorUtil.validarTextoNoVacio(telefono, "teléfono");

        return new Ciudadano(id, nombre.trim(), apellidos.trim(), correo.trim(),
                telefono.trim(), curp.trim().toUpperCase(), direccion);
    }

    public SolicitudTramite crearSolicitud(String folio, Ciudadano ciudadano, TipoTramite tipoTramite)
            throws DatoInvalidoException {
        ValidadorUtil.validarTextoNoVacio(folio, "folio de solicitud");
        if (ciudadano == null) {
            throw new DatoInvalidoException("Debe asociarse un ciudadano válido a la solicitud.");
        }
        if (tipoTramite == null) {
            throw new DatoInvalidoException("Debe seleccionarse un tipo de trámite válido.");
        }
        return new SolicitudTramite(folio, ciudadano, tipoTramite);
    }

    public void validarRequisitos(SolicitudTramite solicitud) throws RequisitoIncompletoException {
        if (solicitud == null) {
            throw new RequisitoIncompletoException("La solicitud no existe.");
        }
        if (!solicitud.estanRequisitosCompletos()) {
            solicitud.cambiarEstado(EstadoTramite.REQUISITOS_INCOMPLETOS,
                    "Faltan requisitos obligatorios o por validar.");
            throw new RequisitoIncompletoException(
                    "La solicitud " + solicitud.getFolioSolicitud() + " no cumple con todos los requisitos obligatorios.");
        }
        solicitud.cambiarEstado(EstadoTramite.PENDIENTE_PAGO,
                "Requisitos validados correctamente. Pendiente de pago.");
    }

    public Pago registrarPago(SolicitudTramite solicitud, String folioPago, String metodoPago,
                              CalculoCostoStrategy estrategiaCosto) throws TramiteException {
        if (solicitud == null) {
            throw new TramiteException("No se puede registrar el pago de una solicitud nula.");
        }
        if (!solicitud.estanRequisitosCompletos()) {
            throw new RequisitoIncompletoException(
                    "No se puede registrar el pago antes de completar los requisitos obligatorios.");
        }
        if (estrategiaCosto == null) {
            throw new DatoInvalidoException("Debe especificarse una estrategia de cálculo de costo.");
        }
        ValidadorUtil.validarTextoNoVacio(folioPago, "folio de pago");
        ValidadorUtil.validarTextoNoVacio(metodoPago, "método de pago");

        double montoCalculado = estrategiaCosto.calcularCostoTotal(solicitud.getTipoTramite());
        ValidadorUtil.validarMontoPositivo(montoCalculado, "derechos de trámite");

        Pago pago = new Pago(folioPago, montoCalculado, LocalDate.now(), metodoPago);
        pago.confirmarPago();
        solicitud.setPago(pago);
        solicitud.cambiarEstado(EstadoTramite.PAGADA, "Pago confirmado con folio " + folioPago);
        return pago;
    }

    public Cita agendarCita(SolicitudTramite solicitud, String folioCita, LocalDateTime fechaHora,
                            String moduloAtencion) throws TramiteException {
        if (solicitud == null) {
            throw new TramiteException("Solicitud inválida para agendar cita.");
        }
        if (solicitud.getPago() == null || !solicitud.getPago().isConfirmado()) {
            throw new TramiteException("No se puede agendar cita sin un pago confirmado.");
        }
        if (fechaHora == null || fechaHora.isBefore(LocalDateTime.now())) {
            throw new DatoInvalidoException("La fecha y hora de la cita deben ser futuras.");
        }
        ValidadorUtil.validarTextoNoVacio(moduloAtencion, "módulo de atención");

        Cita cita = new Cita(folioCita, fechaHora, moduloAtencion);
        cita.confirmar();
        solicitud.setCita(cita);
        solicitud.cambiarEstado(EstadoTramite.CITA_AGENDADA,
                "Cita confirmada en " + moduloAtencion + " para " + fechaHora);
        return cita;
    }

    public void registrarEvaluacionYResolver(SolicitudTramite solicitud, Evaluacion evaluacion)
            throws TramiteException {
        if (solicitud == null || evaluacion == null) {
            throw new DatoInvalidoException("Solicitud y evaluación son obligatorias.");
        }
        solicitud.agregarEvaluacion(evaluacion);
        solicitud.cambiarEstado(EstadoTramite.EN_EVALUACION,
                "Evaluación registrada: " + evaluacion.getFolioEvaluacion());

        boolean todasAprobadas = solicitud.getEvaluaciones().stream().allMatch(Evaluacion::aprobo);
        if (todasAprobadas) {
            solicitud.cambiarEstado(EstadoTramite.APROBADA,
                    "Evaluaciones aprobadas. Licencia lista para emisión.");
        } else {
            solicitud.cambiarEstado(EstadoTramite.REPROGRAMADA,
                    "Una o más evaluaciones no alcanzaron el puntaje mínimo requerido.");
        }
    }

    public RequisitoCumplido crearRequisitoCumplido(model.Requisito req, boolean validado, String rutaDoc) {
        return new RequisitoCumplido(req, LocalDate.now(), validado, rutaDoc);
    }
}