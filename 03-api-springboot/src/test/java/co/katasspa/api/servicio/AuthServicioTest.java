package co.katasspa.api.servicio;

import co.katasspa.api.dto.AuthResponse;
import co.katasspa.api.dto.LoginRequest;
import co.katasspa.api.dto.RegistroRequest;
import co.katasspa.api.excepcion.ReglaNegocioException;
import co.katasspa.api.modelo.Usuario;
import co.katasspa.api.repositorio.UsuarioRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/** Pruebas unitarias del servicio de autenticacion (registro e inicio de sesion). */
class AuthServicioTest {

    private UsuarioRepositorio repositorio;
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();
    private AuthServicio authServicio;

    @BeforeEach
    void preparar() {
        repositorio = mock(UsuarioRepositorio.class);
        authServicio = new AuthServicio(repositorio, encoder);
    }

    @Test
    void registroGuardaLaContrasenaCifrada() {
        when(repositorio.save(any(Usuario.class))).thenAnswer(inv -> {
            Usuario u = inv.getArgument(0);
            u.setId(10);
            return u;
        });
        AuthResponse respuesta = authServicio.registrar(new RegistroRequest("sebastian", "sebas@correo.com", "Clave1234"));
        assertTrue(respuesta.exito());
        assertEquals("CLIENTE", respuesta.rol());
    }

    @Test
    void registroConUsuarioRepetidoFalla() {
        when(repositorio.existsByNombreUsuario("sebastian")).thenReturn(true);
        assertThrows(ReglaNegocioException.class,
                () -> authServicio.registrar(new RegistroRequest("sebastian", "otro@correo.com", "Clave1234")));
    }

    @Test
    void loginCorrectoDevuelveAutenticacionSatisfactoria() {
        Usuario usuario = usuario("sebastian", "Clave1234");
        when(repositorio.findByNombreUsuario("sebastian")).thenReturn(Optional.of(usuario));
        AuthResponse respuesta = authServicio.iniciarSesion(new LoginRequest("sebastian", "Clave1234"));
        assertTrue(respuesta.exito());
        assertEquals(AuthServicio.MENSAJE_EXITO, respuesta.mensaje());
        assertNotEquals("Clave1234", usuario.getContrasena());
    }

    @Test
    void loginConContrasenaIncorrectaDevuelveError() {
        when(repositorio.findByNombreUsuario("sebastian")).thenReturn(Optional.of(usuario("sebastian", "Clave1234")));
        AuthResponse respuesta = authServicio.iniciarSesion(new LoginRequest("sebastian", "otraClave"));
        assertFalse(respuesta.exito());
        assertEquals(AuthServicio.MENSAJE_ERROR, respuesta.mensaje());
    }

    @Test
    void loginConUsuarioInexistenteDevuelveError() {
        when(repositorio.findByNombreUsuario("nadie")).thenReturn(Optional.empty());
        assertFalse(authServicio.iniciarSesion(new LoginRequest("nadie", "Clave1234")).exito());
    }

    private Usuario usuario(String nombre, String clavePlana) {
        Usuario u = new Usuario();
        u.setId(1);
        u.setNombreUsuario(nombre);
        u.setCorreo(nombre + "@correo.com");
        u.setContrasena(encoder.encode(clavePlana));
        u.setRol("CLIENTE");
        return u;
    }
}
