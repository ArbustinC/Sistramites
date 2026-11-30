package model;

public class EvaluacionTeorica extends Evaluacion {
    private final int totalPreguntas;
    private final int aciertos;

    public EvaluacionTeorica(String folioEvaluacion, double puntajeMinimo, int totalPreguntas, int aciertos) {
        super(folioEvaluacion, puntajeMinimo);
        this.totalPreguntas = totalPreguntas;
        this.aciertos = aciertos;
    }

    @Override
    public double obtenerCalificacion() {
        if (totalPreguntas <= 0) {
            return 0.0;
        }
        return (aciertos * 100.0) / totalPreguntas;
    }

    @Override
    public boolean aprobo() {
        return obtenerCalificacion() >= puntajeMinimo;
    }
}
