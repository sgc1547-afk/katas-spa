package co.katasspa.dao;

import co.katasspa.conexion.ConexionBD;
import co.katasspa.modelo.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Objeto de acceso a datos (DAO) para la tabla clientes.
 * Implementa las cuatro operaciones CRUD usando JDBC y sentencias preparadas
 * (PreparedStatement) para evitar inyeccion SQL.
 *
 * @author Juan Sebastian Garzon Martinez
 */
public class ClienteDAO {

    private static final String SQL_INSERTAR =
            "INSERT INTO clientes (nombre, apellido, correo, telefono) VALUES (?, ?, ?, ?)";
    private static final String SQL_LISTAR =
            "SELECT id_cliente, nombre, apellido, correo, telefono FROM clientes ORDER BY id_cliente";
    private static final String SQL_BUSCAR_POR_ID =
            "SELECT id_cliente, nombre, apellido, correo, telefono FROM clientes WHERE id_cliente = ?";
    private static final String SQL_ACTUALIZAR =
            "UPDATE clientes SET nombre = ?, apellido = ?, correo = ?, telefono = ? WHERE id_cliente = ?";
    private static final String SQL_ELIMINAR =
            "DELETE FROM clientes WHERE id_cliente = ?";

    /** INSERCION: guarda un cliente nuevo y devuelve el id generado. */
    public int insertar(Cliente cliente) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            sentencia.setString(1, cliente.getNombre());
            sentencia.setString(2, cliente.getApellido());
            sentencia.setString(3, cliente.getCorreo());
            sentencia.setString(4, cliente.getTelefono());
            sentencia.executeUpdate();
            try (ResultSet llaves = sentencia.getGeneratedKeys()) {
                if (llaves.next()) {
                    cliente.setIdCliente(llaves.getInt(1));
                }
            }
            return cliente.getIdCliente();
        }
    }

    /** CONSULTA: devuelve todos los clientes. */
    public List<Cliente> listar() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_LISTAR);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                clientes.add(mapear(resultado));
            }
        }
        return clientes;
    }

    /** CONSULTA: busca un cliente por su id. */
    public Optional<Cliente> buscarPorId(int idCliente) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_BUSCAR_POR_ID)) {
            sentencia.setInt(1, idCliente);
            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next() ? Optional.of(mapear(resultado)) : Optional.empty();
            }
        }
    }

    /** ACTUALIZACION: modifica los datos de un cliente. Devuelve true si existia. */
    public boolean actualizar(Cliente cliente) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {
            sentencia.setString(1, cliente.getNombre());
            sentencia.setString(2, cliente.getApellido());
            sentencia.setString(3, cliente.getCorreo());
            sentencia.setString(4, cliente.getTelefono());
            sentencia.setInt(5, cliente.getIdCliente());
            return sentencia.executeUpdate() > 0;
        }
    }

    /** ELIMINACION: borra un cliente por su id. Devuelve true si existia. */
    public boolean eliminar(int idCliente) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {
            sentencia.setInt(1, idCliente);
            return sentencia.executeUpdate() > 0;
        }
    }

    private Cliente mapear(ResultSet resultado) throws SQLException {
        return new Cliente(
                resultado.getInt("id_cliente"),
                resultado.getString("nombre"),
                resultado.getString("apellido"),
                resultado.getString("correo"),
                resultado.getString("telefono"));
    }
}
