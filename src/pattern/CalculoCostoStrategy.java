package pattern;

import model.TipoTramite;

public interface CalculoCostoStrategy {
    double calcularCostoTotal(TipoTramite tipoTramite);
}
package pattern;

import model.TipoTramite;

public class CostoPrimeraVezStrategy implements CalculoCostoStrategy {
    private static final double CARGO_EVALUACION_Y_BIOMETRICOS = 180.0;

    @Override
    public double calcularCostoTotal(TipoTramite tipoTramite) {
        if (tipoTramite == null) {
            return 0.0;
        }
        return tipoTramite.getCostoBase() + CARGO_EVALUACION_Y_BIOMETRICOS;
    }
}