package Model;

/**
 * Clase abstracta que representa un alojamiento generico.
 * Contiene la informacion comun de los tipos de alojamiento.
 * 
 * @author Felipe
 * @version 1.0
 */
public abstract class Alojamiento {
    protected String codigo;
    protected String nombre;
    protected String ubicacion;
    protected double precioPorNoche;

    /**
     * Constructor del alojamiento.
     * @param codigo Codigo unico del alojamiento
     * @param nombre Nombre del alojamiento
     * @param ubicacion Ubicacion del alojamiento
     * @param precioPorNoche Precio por noche
     */
    public Alojamiento(String codigo, String nombre, String ubicacion, double precioPorNoche) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.precioPorNoche = precioPorNoche;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }
    public double getPrecioPorNoche() { return precioPorNoche; }

    /**
     * Calcula el costo total de la estadia segun el numero de dias.
     * @param dias Numero de dias de la estadia
     * @return Costo total de la estadia
     */
    public abstract double calcularCostoEstadia(int dias);

    /**
     * Retorna el tipo de alojamiento.
     * @return Tipo de alojamiento
     */
    public abstract String getTipo();

    /**
     * Convierte la informacion del alojamiento a formato CSV.
     * @return Cadena CSV con los datos
     */
    public abstract String toCSV();

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + nombre + " - " + ubicacion + 
               " | Precio/noche: $" + precioPorNoche;
    }
}
