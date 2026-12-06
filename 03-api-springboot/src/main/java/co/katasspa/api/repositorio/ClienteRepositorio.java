package co.katasspa.api.repositorio;

import co.katasspa.api.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/** Acceso a datos de clientes. */
public interface ClienteRepositorio extends JpaRepository<Cliente, Integer> {

    Optional<Cliente> findByCorreo(String correo);

    boolean existsByCorreo(String correo);

    boolean existsByCorreoAndIdNot(String correo, Integer id);
}
