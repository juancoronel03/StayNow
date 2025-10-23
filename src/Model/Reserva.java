package Model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Clase que representa una reserva de alojamiento.
 */
public class Reserva {
    private Cliente cliente;
    private Alojamiento alojamiento;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private double totalReserva;

    public Reserva(Cliente cliente, Alojamiento alojamiento, LocalDate fechaEntrada, LocalDate fechaSalida) {
        this.cliente = cliente;
        this.alojamiento = alojamiento;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.totalReserva = calcularTotal();
    }

    public Cliente getCliente() { return cliente; }
    public Alojamiento getAlojamiento() { return alojamiento; }
    public LocalDate getFechaEntrada() { return fechaEntrada; }
    public LocalDate getFechaSalida() { return fechaSalida; }
    public double getTotalReserva() { return totalReserva; }

    public long calcularDias() {
        return ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
    }

    public double calcularTotal() {
        int dias = (int) calcularDias();
        return alojamiento.calcularCostoEstadia(dias);
    }

    public String toCSV() {
        return cliente.getId() + "," + alojamiento.getCodigo() + "," + fechaEntrada + "," + fechaSalida + "," + totalReserva;
    }

    @Override
    public String toString() {
        return "Reserva de " + cliente.getNombre() + " en " + alojamiento.getNombre() +
               " del " + fechaEntrada + " al " + fechaSalida + " | Total: $" + totalReserva;
    }
}

