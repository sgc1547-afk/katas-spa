package co.katasspa.web.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de abrir la conexion con la base de datos katas_spa.
 * Los datos de conexion corresponden a la configuracion por defecto de XAMPP
 * (usuario root sin contrasena). Se pueden cambiar con variables de entorno.
 *
 * @author Juan Sebastian Garzon Martinez
 */
public final class ConexionBD {

    private static final String URL = valorOPorDefecto("KATAS_DB_URL",
            "jdbc:mysql://localhost:3306/katas_spa?useSSL=false&serverTimezone=America/Bogota&allowPublicKeyRetrieval=true");
    private static final String USUARIO = valorOPorDefecto("KATAS_DB_USER", "root");
    private static final String CONTRASENA = valorOPorDefecto("KATAS_DB_PASSWORD", "");

    static {
        // En aplicaciones web el driver se debe registrar de forma explicita
        cargarDriver("com.mysql.cj.jdbc.Driver");
        cargarDriver("org.mariadb.jdbc.Driver");
    }

    private static void cargarDriver(String clase) {
        try {
            Class.forName(clase);
        } catch (ClassNotFoundException e) {
            // Ese driver no esta en el proyecto; se usa el otro
        }
    }

    private ConexionBD() {
        // Clase utilitaria: no se instancia
    }

    /**
     * Abre una nueva conexion. Quien la usa debe cerrarla (try-with-resources).
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

    private static String valorOPorDefecto(String variable, String valorPorDefecto) {
        String valor = System.getenv(variable);
        return (valor == null || valor.isBlank()) ? valorPorDefecto : valor;
    }
}
