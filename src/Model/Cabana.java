package Model;

/**
 * Clase que representa una cabana.
 */
public class Cabana extends Alojamiento {
    private String zona;
    private int capacidadPersonas;

    public Cabana(String codigo, String nombre, String ubicacion, double precioPorNoche, String zona, int capacidadPersonas) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.zona = zona;
        this.capacidadPersonas = capacidadPersonas;
    }

    public String getZona() { return zona; }
    public int getCapacidadPersonas() { return capacidadPersonas; }

    @Override
    public double calcularCostoEstadia(int dias) {
        double costo = precioPorNoche * dias;
        if (capacidadPersonas > 6) costo += 50000 * dias;
        return costo;
    }

    @Override
    public String getTipo() { return "Cabana"; }

    @Override
    public String toCSV() {
        return codigo + "," + nombre + "," + ubicacion + "," + precioPorNoche + "," + getTipo() + "," + zona + "," + capacidadPersonas;
    }
}

