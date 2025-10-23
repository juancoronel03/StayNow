package Model;

/**
 * Clase que representa un cliente del sistema StayNow.
 */
public class Cliente {
    private String id;
    private String nombre;
    private String email;

    public Cliente(String id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }

    public String toCSV() {
        return id + "," + nombre + "," + email;
    }

    @Override
    public String toString() {
        return nombre + " (" + id + ") - " + email;
    }
}
