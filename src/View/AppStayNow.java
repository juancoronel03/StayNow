package View;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import Controller.ControladorStayNow;
import Model.*;

/**
 * Clase que maneja el menu principal y los submenus del sistema StayNow.
 * Organiza las opciones por secciones: clientes, alojamientos, reservas y pagos.
 * 
 * @author Felipe
 * @version 3.0
 */
public class AppStayNow {

    private Scanner sc = new Scanner(System.in);
    private ControladorStayNow ctrl = new ControladorStayNow();

    /**
     * Inicia el menu principal del sistema StayNow.
     */
    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n===== STAYNOW Felipe Coronel =====");
            System.out.println("1. Gestionar clientes");
            System.out.println("2. Gestionar alojamientos");
            System.out.println("3. Gestionar reservas");
            System.out.println("4. Gestionar pagos");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> menuClientes();
                case 2 -> menuAlojamientos();
                case 3 -> menuReservas();
                case 4 -> menuPagos();
                case 5 -> System.out.println(" Saliendo de nuestro sistema. ¡Hasta luego!");
                default -> System.out.println("Opcion invalida. Intente de nuevo.");
            }
        } while (opcion != 5);

        sc.close();
    }

    // ===================== SUBMENUS =====================

    private void menuClientes() {
        int op;
        do {
            System.out.println("\n--- MENU PARA CLIENTES ---");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Ver clientes");
            System.out.println("3. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> registrarCliente();
                case 2 -> mostrarClientes();
                case 3 -> System.out.println(" Volviendo al menu principal");
                default -> System.out.println("Opcion invalida.");
            }
        } while (op != 3);
    }

    private void menuAlojamientos() {
        int op;
        do {
            System.out.println("\n--- MENU DE ALOJAMIENTOS ---");
            System.out.println("1. Registrar alojamiento");
            System.out.println("2. Ver alojamientos");
            System.out.println("3. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> registrarAlojamiento();
                case 2 -> mostrarAlojamientos();
                case 3 -> System.out.println(" Volviendo al menu principal");
                default -> System.out.println("Opcion invalida.");
            }
        } while (op != 3);
    }

    private void menuReservas() {
        int op;
        do {
            System.out.println("\n--- MENU DE RESERVAS ---");
            System.out.println("1. Crear reserva");
            System.out.println("2. Ver reservas");
            System.out.println("3. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");
            op = sc.nextInt(); sc.nextLine();

            try {
                switch (op) {
                    case 1 -> crearReserva();
                    case 2 -> mostrarReservas();
                    case 3 -> System.out.println(" Volviendo al menu principal");
                    default -> System.out.println("Opcion invalida.");
                }
            } catch (Exception e) {
                System.err.println(" Error: " + e.getMessage());
            }

        } while (op != 3);
    }

    private void menuPagos() {
        int op;
        do {
            System.out.println("\n--- MENU DE PAGOS ---");
            System.out.println("1. Registrar pago (segun reserva)");
            System.out.println("2. Ver pagos");
            System.out.println("3. Volver al menu principal");
            System.out.print("Seleccione una opcion: ");
            op = sc.nextInt(); sc.nextLine();

            switch (op) {
                case 1 -> registrarPagoPorReserva();
                case 2 -> mostrarPagos();
                case 3 -> System.out.println(" Volviendo al menu principal");
                default -> System.out.println("Opcion invalida.");
            }
        } while (op != 3);
    }

    // ===================== METODOS DE ACCION =====================

    private void registrarCliente() {
        System.out.print("ID del cliente: ");
        String id = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        ctrl.registrarCliente(new Cliente(id, nombre, email));
        System.out.println(" Cliente registrado correctamente.");
    }

    private void mostrarClientes() {
        System.out.println("\n===== LISTA DE CLIENTES =====");
        for (Cliente c : ctrl.getClientes()) {
            System.out.println(c);
        }
    }

    private void registrarAlojamiento() {
        System.out.println("Seleccione tipo de alojamiento:");
        System.out.println("1. Hotel");
        System.out.println("2. Apartamento");
        System.out.println("3. Cabana");
        int tipo = sc.nextInt(); sc.nextLine();

        System.out.print("Codigo: ");
        String cod = sc.nextLine();
        System.out.print("Nombre: ");
        String nomA = sc.nextLine();
        System.out.print("Ubicacion: ");
        String ubic = sc.nextLine();
        System.out.print("Precio por noche: ");
        double precio = sc.nextDouble();
        sc.nextLine();

        Alojamiento a = null;

        if (tipo == 1) {
            System.out.print("Estrellas: ");
            int est = sc.nextInt();
            sc.nextLine();
            System.out.print("Incluye desayuno (true/false): ");
            boolean des = sc.nextBoolean();
            a = new Hotel(cod, nomA, ubic, precio, est, des);
        } else if (tipo == 2) {
            System.out.print("Numero de habitaciones: ");
            int hab = sc.nextInt();
            sc.nextLine();
            System.out.print("Tiene parqueadero (true/false): ");
            boolean park = sc.nextBoolean();
            a = new Apartamento(cod, nomA, ubic, precio, hab, park);
        } else if (tipo == 3) {
            sc.nextLine();
            System.out.print("Zona: ");
            String zona = sc.nextLine();
            System.out.print("Capacidad de personas: ");
            int cap = sc.nextInt();
            a = new Cabana(cod, nomA, ubic, precio, zona, cap);
        }

        ctrl.registrarAlojamiento(a);
        System.out.println(" Alojamiento registrado correctamente.");
    }

    private void mostrarAlojamientos() {
        System.out.println("\n===== LISTA DE ALOJAMIENTOS =====");
        for (Alojamiento a : ctrl.getAlojamientos()) {
            System.out.println(a);
        }
    }

    private void crearReserva() throws FechaInvalidaException, ClienteNoEncontradoException {
        System.out.print("ID Cliente: ");
        String idC = sc.nextLine();
        System.out.print("Codigo Alojamiento: ");
        String codA = sc.nextLine();
        System.out.print("Fecha entrada (YYYY-MM-DD): ");
        LocalDate f1 = LocalDate.parse(sc.nextLine());
        System.out.print("Fecha salida (YYYY-MM-DD): ");
        LocalDate f2 = LocalDate.parse(sc.nextLine());
        ctrl.crearReserva(idC, codA, f1, f2);
        System.out.println(" Reserva creada exitosamente.");
    }

    private void mostrarReservas() {
        System.out.println("\n===== LISTA DE RESERVAS =====");
        for (Reserva r : ctrl.getReservas()) {
            System.out.println(r);
        }
    }

    /**
     * Nuevo metodo: permite seleccionar una reserva existente
     * y registrar el pago correspondiente segun su total.
     */
    private void registrarPagoPorReserva() {
        List<Reserva> reservas = ctrl.getReservas();
        if (reservas.isEmpty()) {
            System.out.println(" No hay reservas registradas para pagar.");
            return;
        }

        System.out.println("\n===== SELECCIONAR RESERVA PARA PAGAR =====");
        for (int i = 0; i < reservas.size(); i++) {
            System.out.println((i + 1) + ". " + reservas.get(i));
        }

        System.out.print("Seleccione el numero de reserva: ");
        int indice = sc.nextInt();
        sc.nextLine();

        if (indice < 1 || indice > reservas.size()) {
            System.out.println(" Opcion invalida.");
            return;
        }

        Reserva r = reservas.get(indice - 1);
        long dias = r.calcularDias();
        double total = r.getTotalReserva();

        System.out.println("\n Reserva seleccionada:");
        System.out.println("Cliente: " + r.getCliente().getNombre());
        System.out.println("Alojamiento: " + r.getAlojamiento().getNombre());
        System.out.println("Estadia de " + dias + " noches");
        System.out.println("Total a pagar: $" + total);

        System.out.print("\nID del pago: ");
        String idPago = sc.nextLine();
        System.out.print("Metodo de pago: ");
        String metodo = sc.nextLine();

        Pago p = new Pago(idPago, total, metodo);
        ctrl.registrarPago(p);
        System.out.println(" Pago registrado correctamente por $" + total);
    }

    private void mostrarPagos() {
        System.out.println("\n===== LISTA DE PAGOS =====");
        for (Pago p : ctrl.getPagos()) {
            System.out.println(p);
        }
    }
}
