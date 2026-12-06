package co.katasspa.web.servlet;

import co.katasspa.web.dao.ClienteDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Recibe por POST el formulario HTML de registro de clientes (index.html),
 * valida los datos y los guarda. Por GET muestra el resultado del registro.
 *
 * @author Juan Sebastian Garzon Martinez
 */
@WebServlet(name = "ClienteServlet", urlPatterns = "/clientes")
public class ClienteServlet extends HttpServlet {

    private final ClienteDAO clienteDAO = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // GET: muestra la pagina de confirmacion
        request.getRequestDispatcher("/WEB-INF/vistas/registro-cliente.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String nombre = limpiar(request.getParameter("nombre"));
        String apellido = limpiar(request.getParameter("apellido"));
        String correo = limpiar(request.getParameter("correo"));
        String telefono = limpiar(request.getParameter("telefono"));

        String error = validar(nombre, apellido, correo, telefono);
        try {
            if (error == null && clienteDAO.existeCorreo(correo)) {
                error = "Ya existe un cliente registrado con ese correo";
            }
            if (error == null) {
                clienteDAO.insertar(nombre, apellido, correo, telefono);
                request.setAttribute("mensaje", "Cliente " + nombre + " " + apellido + " registrado correctamente");
            }
        } catch (SQLException e) {
            error = "No fue posible guardar el cliente: " + e.getMessage();
        }
        request.setAttribute("error", error);
        doGet(request, response);
    }

    /** Validaciones del lado del servidor (no se confia solo en el navegador). */
    static String validar(String nombre, String apellido, String correo, String telefono) {
        if (nombre.isEmpty() || apellido.isEmpty()) {
            return "El nombre y el apellido son obligatorios";
        }
        if (!nombre.matches("[\\p{L} ]{2,80}") || !apellido.matches("[\\p{L} ]{2,80}")) {
            return "El nombre y el apellido solo pueden contener letras";
        }
        if (!correo.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) {
            return "El correo no tiene un formato valido";
        }
        if (!telefono.matches("\\d{7,10}")) {
            return "El telefono debe tener entre 7 y 10 digitos";
        }
        return null;
    }

    private static String limpiar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
