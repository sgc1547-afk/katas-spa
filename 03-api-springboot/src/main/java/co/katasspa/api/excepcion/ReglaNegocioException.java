package co.katasspa.api.excepcion;

/** Se lanza cuando una operacion incumple una regla del negocio (HTTP 409). */
public class ReglaNegocioException extends RuntimeException {

    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
