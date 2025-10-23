package Model;

/**
 * Excepcion lanzada cuando un archivo CSV no se encuentra o no puede leerse.
 */
public class ArchivoNoEncontradoException extends Exception {
    public ArchivoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}

