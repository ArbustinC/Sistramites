package model;

import java.time.LocalDate;

public class RequisitoCumplido {
    private Requisito requisito;
    private LocalDate fechaEntrega;
    private boolean validado;
    private String rutaDocumento;

    public RequisitoCumplido() {
    }

    public RequisitoCumplido(Requisito requisito, LocalDate fechaEntrega, boolean validado, String rutaDocumento) {
        this.requisito = requisito;
        this.fechaEntrega = fechaEntrega;
        this.validado = validado;
        this.rutaDocumento = rutaDocumento;
    }

    public void marcarValidado(boolean validado) {
        this.validado = validado;
    }

    public Requisito getRequisito() {
        return requisito;
    }

    public void setRequisito(Requisito requisito) {
        this.requisito = requisito;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public boolean isValidado() {
        return validado;
    }

    public void setValidado(boolean validado) {
        this.validado = validado;
    }

    public String getRutaDocumento() {
        return rutaDocumento;
    }

    public void setRutaDocumento(String rutaDocumento) {
        this.rutaDocumento = rutaDocumento;
    }
}
