package co.katasspa.api.controlador;

import co.katasspa.api.dto.AuthResponse;
import co.katasspa.api.dto.LoginRequest;
import co.katasspa.api.dto.RegistroRequest;
import co.katasspa.api.servicio.AuthServicio;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Servicio web de registro e inicio de sesion.
 * POST /api/auth/registro  -> 201 usuario registrado
 * POST /api/auth/login     -> 200 "Autenticacion satisfactoria" | 401 "Error en la autenticacion"
 *
 * @author Juan Sebastian Garzon Martinez
 */
@RestController
@RequestMapping("/api/auth")
public class AuthControlador {

    private final AuthServicio authServicio;

    public AuthControlador(AuthServicio authServicio) {
        this.authServicio = authServicio;
    }

    @PostMapping("/registro")
    public ResponseEntity<AuthResponse> registrar(@Valid @RequestBody RegistroRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authServicio.registrar(datos));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> iniciarSesion(@Valid @RequestBody LoginRequest datos) {
        AuthResponse respuesta = authServicio.iniciarSesion(datos);
        return respuesta.exito()
                ? ResponseEntity.ok(respuesta)
                : ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(respuesta);
    }
}
