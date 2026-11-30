package model;

import java.util.Objects;

public class Requisito {
    private String clave;
    private String nombre;
    private boolean obligatorio;

    public Requisito() {
    }

    public Requisito(String clave, String nombre, boolean obligatorio) {
        this.clave = clave;
        this.nombre = nombre;
        this.obligatorio = obligatorio;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isObligatorio() {
        return obligatorio;
    }

    public void setObligatorio(boolean obligatorio) {
        this.obligatorio = obligatorio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Requisito that)) return false;
        return Objects.equals(clave, that.clave);
    }

    @Override
    public int hashCode() {
        return Objects.hash(clave);
    }
}