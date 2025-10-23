package Model;

/**
 * Clase que representa un apartamento.
 */
public class Apartamento extends Alojamiento {
    private int numHabitaciones;
    private boolean tieneParqueadero;

    public Apartamento(String codigo, String nombre, String ubicacion, double precioPorNoche, int numHabitaciones, boolean tieneParqueadero) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.numHabitaciones = numHabitaciones;
        this.tieneParqueadero = tieneParqueadero;
    }

    public int getNumHabitaciones() { return numHabitaciones; }
    public boolean isTieneParqueadero() { return tieneParqueadero; }

    @Override
    public double calcularCostoEstadia(int dias) {
        double costo = precioPorNoche * dias;
        if (tieneParqueadero) costo += 15000 * dias;
        return costo;
    }

    @Override
    public String getTipo() { return "Apartamento"; }

    @Override
    public String toCSV() {
        return codigo + "," + nombre + "," + ubicacion + "," + precioPorNoche + "," + getTipo() + "," + numHabitaciones + "," + tieneParqueadero;
    }
}

