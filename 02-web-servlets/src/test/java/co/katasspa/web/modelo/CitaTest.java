package co.katasspa.web.modelo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Pruebas unitarias de las reglas de negocio de las citas.
 * Se usa una fecha fija (lunes 7 de diciembre de 2026) como "hoy".
 */
class CitaTest {

    private static final LocalDate HOY = LocalDate.of(2026, 12, 7);
    private Cita cita;

    @BeforeEach
    void prepararCita() {
        cita = new Cita();
        cita.setIdCliente(1);
        cita.setIdServicio(1);
        cita.setFecha(HOY.plusDays(1));
        cita.setHora(LocalTime.of(10, 0));
    }

    @Test
    void citaValida() {
        assertNull(cita.validar(HOY));
    }

    @Test
    void fechaPasadaNoSePermite() {
        cita.setFecha(HOY.minusDays(1));
        assertEquals("No se pueden agendar citas en fechas pasadas", cita.validar(HOY));
    }

    @Test
    void domingoNoSePermite() {
        cita.setFecha(LocalDate.of(2026, 12, 13));
        assertEquals("El spa no atiende los domingos", cita.validar(HOY));
    }

    @Test
    void horaFueraDeHorarioNoSePermite() {
        cita.setHora(LocalTime.of(19, 30));
        assertEquals("El horario de atencion es de 8:00 a.m. a 7:00 p.m.", cita.validar(HOY));
    }

    @Test
    void sinClienteNoSePermite() {
        cita.setIdCliente(0);
        assertEquals("Debe seleccionar un cliente", cita.validar(HOY));
    }
}
