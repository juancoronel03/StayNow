package Controller;

import java.io.*;
import java.time.LocalDate;
import java.util.*;
import Model.*;

/**
 * Controlador principal del sistema StayNow.
 * Administra los clientes, alojamientos, reservas y pagos,
 * manejando la persistencia mediante archivos CSV.
 * 
 * @author Felipe
 * @version 1.0
 */
public class ControladorStayNow {

    private List<Cliente> clientes = new ArrayList<>();
    private List<Alojamiento> alojamientos = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    private List<Pago> pagos = new ArrayList<>();

    private static final String RUTA_CLIENTES = "src/Persistence/clientes.csv";
    private static final String RUTA_ALOJAMIENTOS = "src/Persistence/alojamientos.csv";
    private static final String RUTA_RESERVAS = "src/Persistence/reservas.csv";
    private static final String RUTA_PAGOS = "src/Persistence/pagos.csv";

    /**
     * Constructor que carga los datos desde los archivos CSV.
     */
    public ControladorStayNow() {
        try {
            cargarClientes();
            cargarAlojamientos();
            cargarReservas();
            cargarPagos();
        } catch (ArchivoNoEncontradoException e) {
            System.err.println("⚠️ " + e.getMessage());
        }
    }

    // ========================= CLIENTES ==============================

    public void registrarCliente(Cliente c) {
        clientes.add(c);
        guardarCliente(c);
    }

    public Cliente buscarCliente(String id) throws ClienteNoEncontradoException {
        for (Cliente c : clientes) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        throw new ClienteNoEncontradoException("Cliente no encontrado: " + id);
    }

    private void guardarCliente(Cliente c) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA_CLIENTES, true))) {
            pw.println(c.toCSV());
        } catch (IOException e) {
            System.err.println("Error al guardar cliente: " + e.getMessage());
        }
    }

    private void cargarClientes() throws ArchivoNoEncontradoException {
        File archivo = new File(RUTA_CLIENTES);
        if (!archivo.exists()) throw new ArchivoNoEncontradoException("Archivo clientes.csv no encontrado.");

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            br.readLine(); // encabezado
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length >= 3) {
                    clientes.add(new Cliente(datos[0], datos[1], datos[2]));
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer clientes: " + e.getMessage());
        }
    }

    // ========================= ALOJAMIENTOS ==============================

    public void registrarAlojamiento(Alojamiento a) {
        alojamientos.add(a);
        guardarAlojamiento(a);
    }

    private void guardarAlojamiento(Alojamiento a) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA_ALOJAMIENTOS, true))) {
            pw.println(a.toCSV());
        } catch (IOException e) {
            System.err.println("Error al guardar alojamiento: " + e.getMessage());
        }
    }

    private void cargarAlojamientos() throws ArchivoNoEncontradoException {
        File archivo = new File(RUTA_ALOJAMIENTOS);
        if (!archivo.exists()) throw new ArchivoNoEncontradoException("Archivo alojamientos.csv no encontrado.");

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            br.readLine();
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");
                if (d.length >= 5) {
                    String tipo = d[4];
                    switch (tipo) {
                        case "Hotel":
                            alojamientos.add(new Hotel(d[0], d[1], d[2], Double.parseDouble(d[3]),
                                                       Integer.parseInt(d[5]), Boolean.parseBoolean(d[6])));
                            break;
                        case "Apartamento":
                            alojamientos.add(new Apartamento(d[0], d[1], d[2], Double.parseDouble(d[3]),
                                                             Integer.parseInt(d[5]), Boolean.parseBoolean(d[6])));
                            break;
                        case "Cabana":
                            alojamientos.add(new Cabana(d[0], d[1], d[2], Double.parseDouble(d[3]),
                                                        d[5], Integer.parseInt(d[6])));
                            break;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer alojamientos: " + e.getMessage());
        }
    }

    public Alojamiento buscarAlojamiento(String codigo) {
        for (Alojamiento a : alojamientos) {
            if (a.getCodigo().equalsIgnoreCase(codigo)) {
                return a;
            }
        }
        return null;
    }

    // ========================= RESERVAS ==============================

    public void crearReserva(String idCliente, String codigoAlojamiento, LocalDate entrada, LocalDate salida)
            throws FechaInvalidaException, ClienteNoEncontradoException {

        if (salida.isBefore(entrada)) {
            throw new FechaInvalidaException("La fecha de salida no puede ser anterior a la de entrada.");
        }

        Cliente c = buscarCliente(idCliente);
        Alojamiento a = buscarAlojamiento(codigoAlojamiento);

        if (a == null) {
            throw new ClienteNoEncontradoException("Alojamiento no encontrado: " + codigoAlojamiento);
        }

        Reserva r = new Reserva(c, a, entrada, salida);
        reservas.add(r);
        guardarReserva(r);
    }

    private void guardarReserva(Reserva r) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA_RESERVAS, true))) {
            pw.println(r.toCSV());
        } catch (IOException e) {
            System.err.println("Error al guardar reserva: " + e.getMessage());
        }
    }

    private void cargarReservas() throws ArchivoNoEncontradoException {
        File archivo = new File(RUTA_RESERVAS);
        if (!archivo.exists()) throw new ArchivoNoEncontradoException("Archivo reservas.csv no encontrado.");

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            br.readLine();
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");
                if (d.length >= 5) {
                    Cliente c = buscarCliente(d[0]);
                    Alojamiento a = buscarAlojamiento(d[1]);
                    LocalDate entrada = LocalDate.parse(d[2]);
                    LocalDate salida = LocalDate.parse(d[3]);
                    reservas.add(new Reserva(c, a, entrada, salida));
                }
            }
        } catch (IOException | ClienteNoEncontradoException e) {
            System.err.println("Error al leer reservas: " + e.getMessage());
        }
    }

    // ========================= PAGOS ==============================

    public void registrarPago(Pago p) {
        pagos.add(p);
        guardarPago(p);
    }

    private void guardarPago(Pago p) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA_PAGOS, true))) {
            pw.println(p.toCSV());
        } catch (IOException e) {
            System.err.println("Error al guardar pago: " + e.getMessage());
        }
    }

    private void cargarPagos() throws ArchivoNoEncontradoException {
        File archivo = new File(RUTA_PAGOS);
        if (!archivo.exists()) throw new ArchivoNoEncontradoException("Archivo pagos.csv no encontrado.");
    }

    // ========================= GETTERS ==============================

    public List<Cliente> getClientes() { return clientes; }
    public List<Alojamiento> getAlojamientos() { return alojamientos; }
    public List<Reserva> getReservas() { return reservas; }
    public List<Pago> getPagos() { return pagos; }
}
