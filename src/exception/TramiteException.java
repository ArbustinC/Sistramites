package exception;

public class TramiteException extends Exception {
    public TramiteException(String mensaje) {
        super(mensaje);
    }

    public TramiteException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
