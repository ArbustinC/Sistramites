package model;

import java.time.LocalDate;

public class Pago {
    private String folio;
    private double monto;
    private LocalDate fechaPago;
    private String metodoPago;
    private boolean confirmado;

    public Pago() {
    }

    public Pago(String folio, double monto, LocalDate fechaPago, String metodoPago) {
        this.folio = folio;
        this.monto = monto;
        this.fechaPago = fechaPago;
        this.metodoPago = metodoPago;
        this.confirmado = false;
    }

    public void confirmarPago() {
        this.confirmado = true;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDate fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public boolean isConfirmado() {
        return confirmado;
    }
}
