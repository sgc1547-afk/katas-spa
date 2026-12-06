package co.katasspa.api.repositorio;

import co.katasspa.api.modelo.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/** Acceso a datos de servicios. */
public interface ServicioRepositorio extends JpaRepository<Servicio, Integer> {

    List<Servicio> findByCategoriaIgnoreCaseOrderByNombre(String categoria);
}
