package co.katasspa.api.servicio;

import co.katasspa.api.dto.CitaRequest;
import co.katasspa.api.dto.CitaResponse;
import co.katasspa.api.excepcion.RecursoNoEncontradoException;
import co.katasspa.api.excepcion.ReglaNegocioException;
import co.katasspa.api.modelo.Cita;
import co.katasspa.api.modelo.EstadoCita;
import co.katasspa.api.modelo.Personal;
import co.katasspa.api.repositorio.CitaRepositorio;
import co.katasspa.api.repositorio.PersonalRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * Logica de negocio del agendamiento de citas.
 * Reglas: no fechas pasadas, no domingos, horario de 8:00 a 19:00
 * y un mismo servicio no puede tener dos citas activas a la misma hora.
 *
 * @author Juan Sebastian Garzon Martinez
 */
@Service
public class CitaServicio {

    static final LocalTime APERTURA = LocalTime.of(8, 0);
    static final LocalTime CIERRE = LocalTime.of(19, 0);

    private final CitaRepositorio citaRepositorio;
    private final ClienteServicio clienteServicio;
    private final ServicioSpaServicio servicioSpaServicio;
    private final PersonalRepositorio personalRepositorio;
    private final Clock reloj;

    @Autowired
    public CitaServicio(CitaRepositorio citaRepositorio, ClienteServicio clienteServicio,
                        ServicioSpaServicio servicioSpaServicio, PersonalRepositorio personalRepositorio) {
        this(citaRepositorio, clienteServicio, servicioSpaServicio, personalRepositorio, Clock.systemDefaultZone());
    }

    /** Constructor que permite fijar la fecha actual en las pruebas unitarias. */
    CitaServicio(CitaRepositorio citaRepositorio, ClienteServicio clienteServicio,
                 ServicioSpaServicio servicioSpaServicio, PersonalRepositorio personalRepositorio, Clock reloj) {
        this.citaRepositorio = citaRepositorio;
        this.clienteServicio = clienteServicio;
        this.servicioSpaServicio = servicioSpaServicio;
        this.personalRepositorio = personalRepositorio;
        this.reloj = reloj;
    }

    public List<CitaResponse> listar(LocalDate fecha, Integer idCliente) {
        List<Cita> citas;
        if (fecha != null) {
            citas = citaRepositorio.findByFechaOrderByHoraAsc(fecha);
        } else if (idCliente != null) {
            citas = citaRepositorio.findByClienteIdOrderByFechaAscHoraAsc(idCliente);
        } else {
            citas = citaRepositorio.findAllByOrderByFechaAscHoraAsc();
        }
        return citas.stream().map(CitaResponse::desde).toList();
    }

    public CitaResponse buscar(Integer id) {
        return CitaResponse.desde(buscarEntidad(id));
    }

    public CitaResponse crear(CitaRequest datos) {
        Cita cita = new Cita();
        cita.setEstado(EstadoCita.PENDIENTE);
        llenarYValidar(cita, datos);
        return CitaResponse.desde(citaRepositorio.save(cita));
    }

    public CitaResponse actualizar(Integer id, CitaRequest datos) {
        Cita cita = buscarEntidad(id);
        if (cita.getEstado() == EstadoCita.ATENDIDA) {
            throw new ReglaNegocioException("No se puede modificar una cita que ya fue atendida");
        }
        llenarYValidar(cita, datos);
        return CitaResponse.desde(citaRepositorio.save(cita));
    }

    public CitaResponse cambiarEstado(Integer id, EstadoCita estado) {
        Cita cita = buscarEntidad(id);
        cita.setEstado(estado);
        return CitaResponse.desde(citaRepositorio.save(cita));
    }

    public void eliminar(Integer id) {
        citaRepositorio.delete(buscarEntidad(id));
    }

    private Cita buscarEntidad(Integer id) {
        return citaRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la cita con id " + id));
    }

    private void llenarYValidar(Cita cita, CitaRequest datos) {
        validarFechaYHora(datos.fecha(), datos.hora());
        cita.setCliente(clienteServicio.buscar(datos.idCliente()));
        cita.setServicio(servicioSpaServicio.buscar(datos.idServicio()));
        cita.setPersonal(buscarPersonal(datos.idPersonal()));
        cita.setFecha(datos.fecha());
        cita.setHora(datos.hora());
        cita.setObservaciones(datos.observaciones() == null || datos.observaciones().isBlank()
                ? null : datos.observaciones().trim());

        int idActual = cita.getId() == null ? 0 : cita.getId();
        long ocupadas = citaRepositorio.countByServicioIdAndFechaAndHoraAndEstadoNotAndIdNot(
                datos.idServicio(), datos.fecha(), datos.hora(), EstadoCita.CANCELADA, idActual);
        if (ocupadas > 0) {
            throw new ReglaNegocioException("Ya existe una cita para ese servicio en la misma fecha y hora");
        }
    }

    void validarFechaYHora(LocalDate fecha, LocalTime hora) {
        if (fecha.isBefore(LocalDate.now(reloj))) {
            throw new ReglaNegocioException("No se pueden agendar citas en fechas pasadas");
        }
        if (fecha.getDayOfWeek() == DayOfWeek.SUNDAY) {
            throw new ReglaNegocioException("El spa no atiende los domingos");
        }
        if (hora.isBefore(APERTURA) || !hora.isBefore(CIERRE)) {
            throw new ReglaNegocioException("El horario de atencion es de 8:00 a.m. a 7:00 p.m.");
        }
    }

    private Personal buscarPersonal(Integer idPersonal) {
        if (idPersonal == null) {
            return null;
        }
        return personalRepositorio.findById(idPersonal)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el personal con id " + idPersonal));
    }
}
