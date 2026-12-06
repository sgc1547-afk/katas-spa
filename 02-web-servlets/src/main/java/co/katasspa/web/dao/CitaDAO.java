package co.katasspa.web.dao;

import co.katasspa.web.conexion.ConexionBD;
import co.katasspa.web.modelo.Cita;
import co.katasspa.web.modelo.Opcion;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Acceso a datos de las citas, y de los clientes y servicios que se muestran
 * en los formularios.
 *
 * @author Juan Sebastian Garzon Martinez
 */
public class CitaDAO {

    private static final String SQL_LISTAR =
            "SELECT c.id_cita, c.id_cliente, c.id_servicio, c.fecha, c.hora, c.estado, c.observaciones, "
            + "CONCAT(cl.nombre, ' ', cl.apellido) AS cliente, s.nombre AS servicio "
            + "FROM citas c "
            + "JOIN clientes cl ON cl.id_cliente = c.id_cliente "
            + "JOIN servicios s ON s.id_servicio = c.id_servicio ";

    public List<Cita> listar() throws SQLException {
        List<Cita> citas = new ArrayList<>();
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_LISTAR + "ORDER BY c.fecha, c.hora");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                citas.add(mapear(rs));
            }
        }
        return citas;
    }

    public Optional<Cita> buscarPorId(int idCita) throws SQLException {
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(SQL_LISTAR + "WHERE c.id_cita = ?")) {
            ps.setInt(1, idCita);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(mapear(rs)) : Optional.empty();
            }
        }
    }

    public void insertar(Cita cita) throws SQLException {
        String sql = "INSERT INTO citas (id_cliente, id_servicio, fecha, hora, estado, observaciones) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            llenarParametros(ps, cita);
            ps.executeUpdate();
        }
    }

    public boolean actualizar(Cita cita) throws SQLException {
        String sql = "UPDATE citas SET id_cliente = ?, id_servicio = ?, fecha = ?, hora = ?, estado = ?, "
                + "observaciones = ? WHERE id_cita = ?";
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            llenarParametros(ps, cita);
            ps.setInt(7, cita.getIdCita());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idCita) throws SQLException {
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement("DELETE FROM citas WHERE id_cita = ?")) {
            ps.setInt(1, idCita);
            return ps.executeUpdate() > 0;
        }
    }

    /** Verifica que no exista otra cita del mismo servicio en la misma fecha y hora. */
    public boolean horarioOcupado(Cita cita) throws SQLException {
        String sql = "SELECT COUNT(*) FROM citas WHERE id_servicio = ? AND fecha = ? AND hora = ? "
                + "AND id_cita <> ? AND estado <> 'CANCELADA'";
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, cita.getIdServicio());
            ps.setDate(2, Date.valueOf(cita.getFecha()));
            ps.setTime(3, Time.valueOf(cita.getHora()));
            ps.setInt(4, cita.getIdCita());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    public List<Opcion> listarClientes() throws SQLException {
        return listarOpciones("SELECT id_cliente, CONCAT(nombre, ' ', apellido) FROM clientes ORDER BY nombre");
    }

    public List<Opcion> listarServicios() throws SQLException {
        return listarOpciones("SELECT id_servicio, nombre FROM servicios ORDER BY nombre");
    }

    private List<Opcion> listarOpciones(String sql) throws SQLException {
        List<Opcion> opciones = new ArrayList<>();
        try (Connection cn = ConexionBD.obtenerConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                opciones.add(new Opcion(rs.getInt(1), rs.getString(2)));
            }
        }
        return opciones;
    }

    private void llenarParametros(PreparedStatement ps, Cita cita) throws SQLException {
        ps.setInt(1, cita.getIdCliente());
        ps.setInt(2, cita.getIdServicio());
        ps.setDate(3, Date.valueOf(cita.getFecha()));
        ps.setTime(4, Time.valueOf(cita.getHora()));
        ps.setString(5, cita.getEstado());
        ps.setString(6, cita.getObservaciones());
    }

    private Cita mapear(ResultSet rs) throws SQLException {
        Cita cita = new Cita();
        cita.setIdCita(rs.getInt("id_cita"));
        cita.setIdCliente(rs.getInt("id_cliente"));
        cita.setIdServicio(rs.getInt("id_servicio"));
        cita.setFecha(rs.getDate("fecha").toLocalDate());
        cita.setHora(rs.getTime("hora").toLocalTime());
        cita.setEstado(rs.getString("estado"));
        cita.setObservaciones(rs.getString("observaciones"));
        cita.setNombreCliente(rs.getString("cliente"));
        cita.setNombreServicio(rs.getString("servicio"));
        return cita;
    }
}
