package co.katasspa.web.modelo;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Cita agendada por un cliente para un servicio del spa (tabla citas).
 * Incluye los nombres del cliente y del servicio para mostrarlos en las vistas.
 *
 * @author Juan Sebastian Garzon Martinez
 */
public class Cita {

    public static final LocalTime HORA_APERTURA = LocalTime.of(8, 0);
    public static final LocalTime HORA_CIERRE = LocalTime.of(19, 0);

    private int idCita;
    private int idCliente;
    private int idServicio;
    private LocalDate fecha;
    private LocalTime hora;
    private String estado = "PENDIENTE";
    private String observaciones;
    private String nombreCliente;
    private String nombreServicio;

    /**
     * Reglas de negocio para agendar una cita.
     *
     * @param hoy fecha actual (se recibe como parametro para poder probarla)
     * @return mensaje de error o null si la cita es valida
     */
    public String validar(LocalDate hoy) {
        if (idCliente <= 0) {
            return "Debe seleccionar un cliente";
        }
        if (idServicio <= 0) {
            return "Debe seleccionar un servicio";
        }
        if (fecha == null || hora == null) {
            return "La fecha y la hora son obligatorias";
        }
        if (fecha.isBefore(hoy)) {
            return "No se pueden agendar citas en fechas pasadas";
        }
        if (fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {
            return "El spa no atiende los domingos";
        }
        if (hora.isBefore(HORA_APERTURA) || !hora.isBefore(HORA_CIERRE)) {
            return "El horario de atencion es de 8:00 a.m. a 7:00 p.m.";
        }
        if (observaciones != null && observaciones.length() > 300) {
            return "Las observaciones no pueden superar 300 caracteres";
        }
        return null;
    }

    public int getIdCita() { return idCita; }
    public void setIdCita(int idCita) { this.idCita = idCita; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public int getIdServicio() { return idServicio; }
    public void setIdServicio(int idServicio) { this.idServicio = idServicio; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    public String getNombreServicio() { return nombreServicio; }
    public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }
}
