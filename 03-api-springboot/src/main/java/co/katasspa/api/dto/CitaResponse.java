package co.katasspa.api.dto;

import co.katasspa.api.modelo.Cita;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalTime;

/** Cita lista para mostrar en el frontend (con nombres en lugar de solo ids). */
public record CitaResponse(
        Integer id,
        Integer idCliente,
        String cliente,
        Integer idServicio,
        String servicio,
        Integer idPersonal,
        String personal,
        LocalDate fecha,
        @JsonFormat(pattern = "HH:mm") LocalTime hora,
        String estado,
        String observaciones) {

    public static CitaResponse desde(Cita cita) {
        return new CitaResponse(
                cita.getId(),
                cita.getCliente().getId(),
                cita.getCliente().getNombre() + " " + cita.getCliente().getApellido(),
                cita.getServicio().getId(),
                cita.getServicio().getNombre(),
                cita.getPersonal() == null ? null : cita.getPersonal().getId(),
                cita.getPersonal() == null ? "Sin asignar" : cita.getPersonal().getNombre(),
                cita.getFecha(),
                cita.getHora(),
                cita.getEstado().name(),
                cita.getObservaciones());
    }
}
