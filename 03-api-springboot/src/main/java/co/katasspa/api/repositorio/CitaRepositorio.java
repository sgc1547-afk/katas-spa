package co.katasspa.api.repositorio;

import co.katasspa.api.modelo.Cita;
import co.katasspa.api.modelo.EstadoCita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/** Acceso a datos de citas. */
public interface CitaRepositorio extends JpaRepository<Cita, Integer> {

    List<Cita> findAllByOrderByFechaAscHoraAsc();

    List<Cita> findByFechaOrderByHoraAsc(LocalDate fecha);

    List<Cita> findByClienteIdOrderByFechaAscHoraAsc(Integer idCliente);

    /** Cuenta citas activas del mismo servicio en la misma fecha y hora (excluye la cita que se edita). */
    long countByServicioIdAndFechaAndHoraAndEstadoNotAndIdNot(
            Integer idServicio, LocalDate fecha, LocalTime hora, EstadoCita estado, Integer idCita);
}
