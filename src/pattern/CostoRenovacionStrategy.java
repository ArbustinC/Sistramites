package pattern;

import model.TipoTramite;

public class CostoRenovacionStrategy implements CalculoCostoStrategy {
    private static final double DESCUENTO_RENOVACION = 0.10;

    @Override
    public double calcularCostoTotal(TipoTramite tipoTramite) {
        if (tipoTramite == null) {
            return 0.0;
        }
        double base = tipoTramite.getCostoBase();
        return base - (base * DESCUENTO_RENOVACION);
    }
}
