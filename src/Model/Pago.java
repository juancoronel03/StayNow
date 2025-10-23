package Model;

import java.time.LocalDateTime;

/**
 * Clase que representa un pago asociado a una reserva.
 */
public class Pago {
    private String idPago;
    private double monto;
    private String metodoPago;
    private LocalDateTime fechaPago;

    public Pago(String idPago, double monto, String metodoPago) {
        this.idPago = idPago;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.fechaPago = LocalDateTime.now();
    }

    public String getIdPago() { return idPago; }
    public double getMonto() { return monto; }
    public String getMetodoPago() { return metodoPago; }
    public LocalDateTime getFechaPago() { return fechaPago; }

    public String toCSV() {
        return idPago + "," + monto + "," + metodoPago + "," + fechaPago;
    }

    @Override
    public String toString() {
        return "Pago #" + idPago + " | $" + monto + " por " + metodoPago + " el " + fechaPago;
    }
}

