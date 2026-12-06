package co.katasspa.api.servicio;

import co.katasspa.api.excepcion.ReglaNegocioException;
import co.katasspa.api.repositorio.CitaRepositorio;
import co.katasspa.api.repositorio.PersonalRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

/** Pruebas unitarias de las reglas de agendamiento. "Hoy" es el lunes 7 de diciembre de 2026. */
class CitaServicioTest {

    private static final ZoneId BOGOTA = ZoneId.of("America/Bogota");
    private static final LocalDate HOY = LocalDate.of(2026, 12, 7);
    private CitaServicio servicio;

    @BeforeEach
    void preparar() {
        Clock reloj = Clock.fixed(HOY.atStartOfDay(BOGOTA).toInstant(), BOGOTA);
        servicio = new CitaServicio(mock(CitaRepositorio.class), mock(ClienteServicio.class),
                mock(ServicioSpaServicio.class), mock(PersonalRepositorio.class), reloj);
    }

    @Test
    void citaEnHorarioValidoSeAcepta() {
        assertDoesNotThrow(() -> servicio.validarFechaYHora(HOY.plusDays(1), LocalTime.of(10, 0)));
    }

    @Test
    void fechaPasadaSeRechaza() {
        ReglaNegocioException ex = assertThrows(ReglaNegocioException.class,
                () -> servicio.validarFechaYHora(HOY.minusDays(1), LocalTime.of(10, 0)));
        assertEquals("No se pueden agendar citas en fechas pasadas", ex.getMessage());
    }

    @Test
    void domingoSeRechaza() {
        assertThrows(ReglaNegocioException.class,
                () -> servicio.validarFechaYHora(LocalDate.of(2026, 12, 13), LocalTime.of(10, 0)));
    }

    @Test
    void horaAntesDeAbrirSeRechaza() {
        assertThrows(ReglaNegocioException.class,
                () -> servicio.validarFechaYHora(HOY.plusDays(1), LocalTime.of(7, 30)));
    }

    @Test
    void horaDeCierreSeRechaza() {
        assertThrows(ReglaNegocioException.class,
                () -> servicio.validarFechaYHora(HOY.plusDays(1), LocalTime.of(19, 0)));
    }
}
