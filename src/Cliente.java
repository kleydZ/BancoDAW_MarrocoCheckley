/**
 * Representa a un cliente del banco. Cada cliente tiene un DNI unico,
 * nombre, apellidos y un correo electronico de contacto, y puede ser
 * titular de una o varias cuentas bancarias.
 */
public class Cliente {

    private String dni;
    private String nombre;
    private String apellidos;
    private String email;

    /**
     * Crea un nuevo cliente con sus datos personales.
     *
     * @param dni        DNI del cliente
     * @param nombre     nombre del cliente
     * @param apellidos  apellidos del cliente
     * @param email      correo electronico de contacto
     */
    public Cliente(String dni, String nombre, String apellidos, String email) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
    }

    /**
     * Devuelve el DNI del cliente.
     *
     * @return DNI almacenado
     */
    public String obtenerDni() {
        return dni;
    }

    /**
     * Devuelve el nombre completo del cliente,
     * formado por su nombre y sus apellidos.
     *
     * @return nombre y apellidos concatenados
     */
    public String obtenerNombreCompleto() {
        return nombre + " " + apellidos;
    }

    /**
     * Devuelve el correo electronico del cliente.
     *
     * @return email almacenado
     */
    public String obtenerEmail() {
        return email;
    }

    /**
     * Cambia el correo electronico del cliente.
     *
     * @param nuevoEmail nuevo email que se quiere asignar
     */
    public void cambiarEmail(String nuevoEmail) {
        this.email = nuevoEmail;
    }
}
