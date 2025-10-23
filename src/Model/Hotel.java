package Model;

/**
 * Clase que representa un hotel.
 */
public class Hotel extends Alojamiento {
    private int estrellas;
    private boolean servicioDesayuno;

    public Hotel(String codigo, String nombre, String ubicacion, double precioPorNoche, int estrellas, boolean servicioDesayuno) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.estrellas = estrellas;
        this.servicioDesayuno = servicioDesayuno;
    }

    public int getEstrellas() { return estrellas; }
    public boolean isServicioDesayuno() { return servicioDesayuno; }

    @Override
    public double calcularCostoEstadia(int dias) {
        double costoBase = precioPorNoche * dias;
        if (servicioDesayuno) costoBase += 30000 * dias;
        return costoBase + (estrellas * 0.05 * costoBase);
    }

    @Override
    public String getTipo() { return "Hotel"; }

    @Override
    public String toCSV() {
        return codigo + "," + nombre + "," + ubicacion + "," + precioPorNoche + "," + getTipo() + "," + estrellas + "," + servicioDesayuno;
    }
}

