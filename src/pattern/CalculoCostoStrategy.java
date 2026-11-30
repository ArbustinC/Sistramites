package pattern;

import model.TipoTramite;

public interface CalculoCostoStrategy {
    double calcularCostoTotal(TipoTramite tipoTramite);
}
