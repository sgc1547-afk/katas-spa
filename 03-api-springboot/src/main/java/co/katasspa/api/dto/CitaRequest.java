package co.katasspa.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalTime;

/** Datos para agendar o modificar una cita. Fecha: yyyy-MM-dd, hora: HH:mm. */
public record CitaRequest(
        @NotNull(message = "El cliente es obligatorio") Integer idCliente,
        @NotNull(message = "El servicio es obligatorio") Integer idServicio,
        Integer idPersonal,
        @NotNull(message = "La fecha es obligatoria") LocalDate fecha,
        @NotNull(message = "La hora es obligatoria") @JsonFormat(pattern = "HH:mm") LocalTime hora,
        @Size(max = 300, message = "Las observaciones no pueden superar 300 caracteres") String observaciones) {
}
