package utils;

import exception.DatoInvalidoException;

public final class ValidadorUtil {
    private ValidadorUtil() {
    }

    public static void validarTextoNoVacio(String valor, String nombreCampo) throws DatoInvalidoException {
        if (valor == null || valor.isBlank()) {
            throw new DatoInvalidoException("El campo '" + nombreCampo + "' no puede estar vacío.");
        }
    }

    public static void validarCurp(String curp) throws DatoInvalidoException {
        if (curp == null || !curp.trim().toUpperCase().matches("^[A-Z0-9]{18}$")) {
            throw new DatoInvalidoException("La CURP debe tener exactamente 18 caracteres alfanuméricos.");
        }
    }

    public static void validarCorreo(String correo) throws DatoInvalidoException {
        if (correo == null || !correo.matches("^[\\w._%+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new DatoInvalidoException("El correo electrónico proporcionado no tiene un formato válido.");
        }
    }

    public static void validarMontoPositivo(double monto, String concepto) throws DatoInvalidoException {
        if (monto <= 0) {
            throw new DatoInvalidoException("El monto de '" + concepto + "' debe ser mayor a cero.");
        }
    }
}
