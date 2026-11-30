package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TipoTramite {
    private String codigo;
    private String nombre;
    private String modalidad; // Primera vez, Renovación, Reposición
    private double costoBase;
    private final List<Requisito> requisitosObligatorios;

    public TipoTramite() {
        this.requisitosObligatorios = new ArrayList<>();
    }

    public TipoTramite(String codigo, String nombre, String modalidad, double costoBase) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.modalidad = modalidad;
        this.costoBase = costoBase;
        this.requisitosObligatorios = new ArrayList<>();
    }

    public void agregarRequisito(Requisito requisito) {
        if (requisito != null && !requisitosObligatorios.contains(requisito)) {
            requisitosObligatorios.add(requisito);
        }
    }

    public List<Requisito> getRequisitosObligatorios() {
        return Collections.unmodifiableList(requisitosObligatorios);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getModalidad() {
        return modalidad;
    }

    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }
}