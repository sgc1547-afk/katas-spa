package co.katasspa.api.dto;

import co.katasspa.api.modelo.EstadoCita;
import jakarta.validation.constraints.NotNull;

/** Cambio de estado de una cita. */
public record EstadoRequest(@NotNull(message = "El estado es obligatorio") EstadoCita estado) {
}
