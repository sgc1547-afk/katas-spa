package co.katasspa.modelo;

/**
 * Representa a un cliente del spa (tabla clientes).
 *
 * @author Juan Sebastian Garzon Martinez
 */
public class Cliente {

    private int idCliente;
    private String nombre;
    private String apellido;
    private String correo;
    private String telefono;

    public Cliente() {
    }

    public Cliente(String nombre, String apellido, String correo, String telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
    }

    public Cliente(int idCliente, String nombre, String apellido, String correo, String telefono) {
        this(nombre, apellido, correo, telefono);
        this.idCliente = idCliente;
    }

    /**
     * Valida los datos antes de guardarlos en la base de datos.
     *
     * @return mensaje de error o null si los datos son correctos
     */
    public String validar() {
        if (nombre == null || nombre.isBlank()) {
            return "El nombre es obligatorio";
        }
        if (apellido == null || apellido.isBlank()) {
            return "El apellido es obligatorio";
        }
        if (correo == null || !correo.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            return "El correo no tiene un formato valido";
        }
        if (telefono == null || !telefono.matches("^\\d{7,10}$")) {
            return "El telefono debe tener entre 7 y 10 digitos";
        }
        return null;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return String.format("%-4d %-15s %-15s %-30s %-12s",
                idCliente, nombre, apellido, correo, telefono);
    }
}
