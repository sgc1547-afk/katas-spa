package co.katasspa.api.repositorio;

import co.katasspa.api.modelo.Personal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Acceso a datos del personal. */
public interface PersonalRepositorio extends JpaRepository<Personal, Integer> {

    List<Personal> findByActivoTrueOrderByNombre();
}
