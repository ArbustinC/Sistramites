package pattern;

import model.TipoTramite;

public class CostoReposicionStrategy implements CalculoCostoStrategy {
    private static final double CARGO_REPOSICION = 120.0;

    @Override
    public double calcularCostoTotal(TipoTramite tipoTramite) {
        if (tipoTramite == null) {
            return 0.0;
        }
        return tipoTramite.getCostoBase() + CARGO_REPOSICION;
    }
}
