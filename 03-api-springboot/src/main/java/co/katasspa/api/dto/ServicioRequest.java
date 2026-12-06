package co.katasspa.api.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/** Datos para crear o actualizar un servicio. */
public record ServicioRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
        String nombre,

        @NotBlank(message = "La descripcion es obligatoria")
        @Size(max = 500, message = "La descripcion no puede superar 500 caracteres")
        String descripcion,

        @NotBlank(message = "La categoria es obligatoria")
        String categoria,

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "1000", message = "El precio minimo es 1000")
        BigDecimal precio,

        @NotNull(message = "La duracion es obligatoria")
        @Min(value = 15, message = "La duracion minima es 15 minutos")
        @Max(value = 240, message = "La duracion maxima es 240 minutos")
        Integer duracionMin) {
}
