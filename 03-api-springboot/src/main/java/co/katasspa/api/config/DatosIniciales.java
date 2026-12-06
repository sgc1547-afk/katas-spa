package co.katasspa.api.config;

import co.katasspa.api.modelo.Usuario;
import co.katasspa.api.repositorio.UsuarioRepositorio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Al iniciar la API crea el usuario administrador si no existe.
 * Usuario: admin  /  Contrasena: Admin123*
 */
@Component
public class DatosIniciales implements CommandLineRunner {

    private static final Logger LOG = LoggerFactory.getLogger(DatosIniciales.class);

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;

    public DatosIniciales(UsuarioRepositorio usuarioRepositorio, PasswordEncoder passwordEncoder) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!usuarioRepositorio.existsByNombreUsuario("admin")) {
            Usuario admin = new Usuario();
            admin.setNombreUsuario("admin");
            admin.setCorreo("admin@katasspa.com");
            admin.setContrasena(passwordEncoder.encode("Admin123*"));
            admin.setRol("ADMIN");
            usuarioRepositorio.save(admin);
            LOG.info("Usuario administrador creado: admin / Admin123*");
        }
    }
}
