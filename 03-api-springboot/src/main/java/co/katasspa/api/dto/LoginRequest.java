package co.katasspa.api.dto;

import jakarta.validation.constraints.NotBlank;

/** Datos que recibe el servicio de inicio de sesion. */
public record LoginRequest(
        @NotBlank(message = "El nombre de usuario es obligatorio") String nombreUsuario,
        @NotBlank(message = "La contrasena es obligatoria") String contrasena) {
}
