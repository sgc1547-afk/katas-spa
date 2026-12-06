package co.katasspa.web.servlet;

import co.katasspa.web.dao.CitaDAO;
import co.katasspa.web.modelo.Cita;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.Optional;

/**
 * Controlador del modulo de citas.
 * GET  /citas                      -> lista de citas
 * GET  /citas?accion=nueva         -> formulario vacio
 * GET  /citas?accion=editar&id=N   -> formulario con los datos de la cita
 * POST /citas (accion=guardar)     -> crea o actualiza
 * POST /citas (accion=eliminar)    -> elimina
 *
 * @author Juan Sebastian Garzon Martinez
 */
@WebServlet(name = "CitaServlet", urlPatterns = "/citas")
public class CitaServlet extends HttpServlet {

    private static final String VISTA_LISTA = "/WEB-INF/vistas/citas.jsp";
    private static final String VISTA_FORMULARIO = "/WEB-INF/vistas/cita-form.jsp";

    private final CitaDAO citaDAO = new CitaDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = valor(request.getParameter("accion"));
        try {
            switch (accion) {
                case "nueva" -> mostrarFormulario(request, response, new Cita());
                case "editar" -> {
                    Optional<Cita> cita = citaDAO.buscarPorId(entero(request.getParameter("id")));
                    if (cita.isPresent()) {
                        mostrarFormulario(request, response, cita.get());
                    } else {
                        request.getSession().setAttribute("error", "La cita no existe");
                        response.sendRedirect(request.getContextPath() + "/citas");
                    }
                }
                default -> {
                    request.setAttribute("citas", citaDAO.listar());
                    request.getRequestDispatcher(VISTA_LISTA).forward(request, response);
                }
            }
        } catch (SQLException e) {
            throw new ServletException("Error consultando las citas", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String accion = valor(request.getParameter("accion"));
        try {
            if ("eliminar".equals(accion)) {
                boolean eliminada = citaDAO.eliminar(entero(request.getParameter("id")));
                mensaje(request, eliminada ? "Cita eliminada" : "La cita no existe");
                response.sendRedirect(request.getContextPath() + "/citas");
                return;
            }

            Cita cita = leerFormulario(request);
            String error = cita.getFecha() == null || cita.getHora() == null
                    ? "La fecha y la hora deben tener un formato valido"
                    : cita.validar(LocalDate.now());
            if (error == null && citaDAO.horarioOcupado(cita)) {
                error = "Ya existe una cita para ese servicio en la misma fecha y hora";
            }
            if (error != null) {
                request.setAttribute("error", error);
                mostrarFormulario(request, response, cita);
                return;
            }

            if (cita.getIdCita() > 0) {
                citaDAO.actualizar(cita);
                mensaje(request, "Cita actualizada correctamente");
            } else {
                citaDAO.insertar(cita);
                mensaje(request, "Cita agendada correctamente");
            }
            // Patron POST-Redirect-GET para evitar reenvios del formulario
            response.sendRedirect(request.getContextPath() + "/citas");
        } catch (SQLException e) {
            throw new ServletException("Error guardando la cita", e);
        }
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response, Cita cita)
            throws ServletException, IOException, SQLException {
        request.setAttribute("cita", cita);
        request.setAttribute("clientes", citaDAO.listarClientes());
        request.setAttribute("servicios", citaDAO.listarServicios());
        request.getRequestDispatcher(VISTA_FORMULARIO).forward(request, response);
    }

    private Cita leerFormulario(HttpServletRequest request) {
        Cita cita = new Cita();
        cita.setIdCita(entero(request.getParameter("idCita")));
        cita.setIdCliente(entero(request.getParameter("idCliente")));
        cita.setIdServicio(entero(request.getParameter("idServicio")));
        try {
            cita.setFecha(LocalDate.parse(valor(request.getParameter("fecha"))));
            cita.setHora(LocalTime.parse(valor(request.getParameter("hora"))));
        } catch (DateTimeParseException e) {
            // Se deja en null y la validacion devuelve el mensaje de error
        }
        String estado = valor(request.getParameter("estado"));
        cita.setEstado(estado.isEmpty() ? "PENDIENTE" : estado);
        String observaciones = valor(request.getParameter("observaciones"));
        cita.setObservaciones(observaciones.isEmpty() ? null : observaciones);
        return cita;
    }

    private void mensaje(HttpServletRequest request, String texto) {
        request.getSession().setAttribute("mensaje", texto);
    }

    private static String valor(String texto) {
        return texto == null ? "" : texto.trim();
    }

    private static int entero(String texto) {
        try {
            return Integer.parseInt(valor(texto));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
