package model;

public abstract class Evaluacion {
    protected String folioEvaluacion;
    protected double puntajeMinimo;

    public Evaluacion() {
    }

    public Evaluacion(String folioEvaluacion, double puntajeMinimo) {
        this.folioEvaluacion = folioEvaluacion;
        this.puntajeMinimo = puntajeMinimo;
    }

    public abstract boolean aprobo();

    public abstract double obtenerCalificacion();

    public String getFolioEvaluacion() {
        return folioEvaluacion;
    }

    public double getPuntajeMinimo() {
        return puntajeMinimo;
    }
}
