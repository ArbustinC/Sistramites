package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ciudadano extends Persona {
    private String curp;
    private String direccion;
    private final List<SolicitudTramite> solicitudes;

    public Ciudadano() {
        this.solicitudes = new ArrayList<>();
    }

    public Ciudadano(int idPersona, String nombre, String apellidos, String correo,
                     String telefono, String curp, String direccion) {
        super(idPersona, nombre, apellidos, correo, telefono);
        this.curp = curp;
        this.direccion = direccion;
        this.solicitudes = new ArrayList<>();
    }

    public void agregarSolicitud(SolicitudTramite solicitud) {
        if (solicitud != null) {
            this.solicitudes.add(solicitud);
        }
    }

    public List<SolicitudTramite> getSolicitudes() {
        return Collections.unmodifiableList(solicitudes);
    }

    public String getCurp() {
        return curp;
    }

    public void setCurp(String curp) {
        this.curp = curp;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}