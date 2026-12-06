package co.katasspa.api.servicio;

import co.katasspa.api.dto.AuthResponse;
import co.katasspa.api.dto.LoginRequest;
import co.katasspa.api.dto.RegistroRequest;
import co.katasspa.api.excepcion.ReglaNegocioException;
import co.katasspa.api.modelo.Usuario;
import co.katasspa.api.repositorio.UsuarioRepositorio;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Logica de registro e inicio de sesion.
 *
 * @author Juan Sebastian Garzon Martinez
 */
@Service
public class AuthServicio {

    public static final String MENSAJE_EXITO = "Autenticacion satisfactoria";
    public static final String MENSAJE_ERROR = "Error en la autenticacion: usuario o contrasena incorrectos";

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;

    public AuthServicio(UsuarioRepositorio usuarioRepositorio, PasswordEncoder passwordEncoder) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.passwordEncoder = passwordEncoder;
    }

    /** Registra un usuario nuevo con rol CLIENTE y la contrasena cifrada. */
    public AuthResponse registrar(RegistroRequest datos) {
        String nombreUsuario = datos.nombreUsuario().trim();
        String correo = datos.correo().trim().toLowerCase();
        if (usuarioRepositorio.existsByNombreUsuario(nombreUsuario)) {
            throw new ReglaNegocioException("El nombre de usuario ya esta registrado");
        }
        if (usuarioRepositorio.existsByCorreo(correo)) {
            throw new ReglaNegocioException("El correo ya esta registrado");
        }
        Usuario usuario = new Usuario();
        usuario.setNombreUsuario(nombreUsuario);
        usuario.setCorreo(correo);
        usuario.setContrasena(passwordEncoder.encode(datos.contrasena()));
        usuario.setRol("CLIENTE");
        Usuario guardado = usuarioRepositorio.save(usuario);
        return new AuthResponse(true, "Usuario registrado correctamente",
                guardado.getId(), guardado.getNombreUsuario(), guardado.getRol());
    }

    /** Verifica usuario y contrasena. Devuelve exito=false si no coinciden. */
    public AuthResponse iniciarSesion(LoginRequest datos) {
        Optional<Usuario> usuario = usuarioRepositorio.findByNombreUsuario(datos.nombreUsuario().trim());
        if (usuario.isEmpty() || !passwordEncoder.matches(datos.contrasena(), usuario.get().getContrasena())) {
            return AuthResponse.error(MENSAJE_ERROR);
        }
        Usuario u = usuario.get();
        return new AuthResponse(true, MENSAJE_EXITO, u.getId(), u.getNombreUsuario(), u.getRol());
    }
}
