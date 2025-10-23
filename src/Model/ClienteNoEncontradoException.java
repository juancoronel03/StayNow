package Model;

/**
 * Excepcion lanzada cuando un cliente no existe en el sistema.
 */
public class ClienteNoEncontradoException extends Exception {
    public ClienteNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}

