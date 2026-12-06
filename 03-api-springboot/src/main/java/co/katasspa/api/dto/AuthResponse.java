package co.katasspa.api.dto;

/** Respuesta de los servicios de registro e inicio de sesion. Nunca incluye la contrasena. */
public record AuthResponse(boolean exito, String mensaje, Integer idUsuario, String nombreUsuario, String rol) {

    public static AuthResponse error(String mensaje) {
        return new AuthResponse(false, mensaje, null, null, null);
    }
}
