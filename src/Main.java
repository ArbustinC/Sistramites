import exception.TramiteException;
import java.time.LocalDateTime;
import model.Cita;
import model.Ciudadano;
import model.EvaluacionPractica;
import model.EvaluacionTeorica;
import model.Pago;
import model.Requisito;
import model.SolicitudTramite;
import model.TipoTramite;
import pattern.CalculoCostoStrategy;
import pattern.CostoPrimeraVezStrategy;
import service.GestorTramiteService;

public class Main {
    public static void main(String[] args) {
        GestorTramiteService gestor = new GestorTramiteService();

        System.out.println("=== SIMULACIÓN DEL FLUJO DE TRÁMITE DE LICENCIA DE CONDUCIR ===");

        try {
            // 1. Registrar ciudadano
            Ciudadano ciudadano = gestor.registrarCiudadano(
                    101,
                    "Ana Sofía",
                    "López Ruiz",
                    "ana.lopez@correo.gob.mx",
                    "5512345678",
                    "LORA980512MDFRRL04",
                    "Av. Hidalgo 45, Centro"
            );
            System.out.println("Ciudadano registrado: " + ciudadano.getNombreCompleto()
                    + " | CURP: " + ciudadano.getCurp());

            // 2. Configurar tipo de trámite y requisitos (agregación)
            Requisito reqIne = new Requisito("REQ-INE", "Identificación oficial vigente", true);
            Requisito reqCurp = new Requisito("REQ-CURP", "CURP certificada", true);
            Requisito reqDom = new Requisito("REQ-DOM", "Comprobante de domicilio", true);

            TipoTramite licenciaPrimeraVez = new TipoTramite(
                    "LIC-A-1V", "Licencia Tipo A", "Primera vez", 950.0);
            licenciaPrimeraVez.agregarRequisito(reqIne);
            licenciaPrimeraVez.agregarRequisito(reqCurp);
            licenciaPrimeraVez.agregarRequisito(reqDom);

            // 3. Crear solicitud asociada al ciudadano
            SolicitudTramite solicitud = gestor.crearSolicitud(
                    "SOL-2026-001", ciudadano, licenciaPrimeraVez);
            System.out.println("Solicitud creada: " + solicitud.getFolioSolicitud()
                    + " | Estado inicial: " + solicitud.getEstado());

            // 4. Agregar requisitos cumplidos (composición) y validar
            solicitud.agregarRequisitoCumplido(
                    gestor.crearRequisitoCumplido(reqIne, true, "/docs/ine.pdf"));
            solicitud.agregarRequisitoCumplido(
                    gestor.crearRequisitoCumplido(reqCurp, true, "/docs/curp.pdf"));
            solicitud.agregarRequisitoCumplido(
                    gestor.crearRequisitoCumplido(reqDom, true, "/docs/domicilio.pdf"));

            gestor.validarRequisitos(solicitud);
            System.out.println("Estado tras validar requisitos: " + solicitud.getEstado());

            // 5. Calcular costo con patrón Strategy y registrar pago
            CalculoCostoStrategy estrategiaCosto = new CostoPrimeraVezStrategy();
            Pago pago = gestor.registrarPago(solicitud, "PAG-8841", "Ventanilla / Tarjeta", estrategiaCosto);
            System.out.println("Pago confirmado: " + pago.getFolio()
                    + " | Monto: $" + pago.getMonto()
                    + " | Estado solicitud: " + solicitud.getEstado());

            // 6. Agendar cita
            Cita cita = gestor.agendarCita(
                    solicitud, "CIT-309", LocalDateTime.now().plusDays(2), "Módulo Central - Ventanilla 03");
            System.out.println("Cita agendada: " + cita.getFolioCita()
                    + " | Estado cita: " + cita.getEstadoCita()
                    + " | Estado solicitud: " + solicitud.getEstado());

            // 7. Registrar evaluaciones y emitir resolución
            gestor.registrarEvaluacionYResolver(
                    solicitud, new EvaluacionTeorica("EV-TEO-01", 80.0, 20, 18));
            gestor.registrarEvaluacionYResolver(
                    solicitud, new EvaluacionPractica("EV-PRA-01", 80.0, 1, 0));

            System.out.println("Estado final de la solicitud: " + solicitud.getEstado()
                    + " | Observación: " + solicitud.getObservaciones());
            System.out.println("Total de solicitudes del ciudadano: " + ciudadano.getSolicitudes().size());

        } catch (TramiteException e) {
            System.err.println("Error en el trámite: " + e.getMessage());
        }

        // 8. Prueba intencional de manejo de excepciones (CURP inválida)
        System.out.println("\n=== PRUEBA DE MANEJO DE EXCEPCIONES (DATO INVÁLIDO) ===");
        try {
            gestor.registrarCiudadano(
                    102, "Carlos", "Pérez", "correo-no-valido", "5500000000", "CURP_CORTA", "Calle 1");
        } catch (TramiteException e) {
            System.out.println("Excepción controlada correctamente: " + e.getMessage());
        }
    }
}