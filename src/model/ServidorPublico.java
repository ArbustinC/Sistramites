package model;

public class ServidorPublico extends Persona {
    private String numeroEmpleado;
    private String area;
    private String cargo;

    public ServidorPublico() {
    }

    public ServidorPublico(int idPersona, String nombre, String apellidos, String correo,
                           String telefono, String numeroEmpleado, String area, String cargo) {
        super(idPersona, nombre, apellidos, correo, telefono);
        this.numeroEmpleado = numeroEmpleado;
        this.area = area;
        this.cargo = cargo;
    }

    public String getNumeroEmpleado() {
        return numeroEmpleado;
    }

    public void setNumeroEmpleado(String numeroEmpleado) {
        this.numeroEmpleado = numeroEmpleado;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}