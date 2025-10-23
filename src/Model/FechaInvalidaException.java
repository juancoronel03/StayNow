package Model;

/**
 * Excepcion lanzada cuando las fechas no son validas.
 */
public class FechaInvalidaException extends Exception {
    public FechaInvalidaException(String mensaje) {
        super(mensaje);
    }
}


