package model;

public class EvaluacionPractica extends Evaluacion {
    private final int faltasLeves;
    private final int faltasGraves;

    public EvaluacionPractica(String folioEvaluacion, double puntajeMinimo, int faltasLeves, int faltasGraves) {
        super(folioEvaluacion, puntajeMinimo);
        this.faltasLeves = faltasLeves;
        this.faltasGraves = faltasGraves;
    }

    @Override
    public double obtenerCalificacion() {
        double puntos = 100.0 - (faltasLeves * 5.0) - (faltasGraves * 25.0);
        return Math.max(0.0, puntos);
    }

    @Override
    public boolean aprobo() {
        return faltasGraves == 0 && obtenerCalificacion() >= puntajeMinimo;
    }
}
