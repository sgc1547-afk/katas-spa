package co.katasspa.modelo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Pruebas unitarias de las validaciones del cliente.
 */
class ClienteTest {

    @Test
    void clienteConDatosCorrectosEsValido() {
        Cliente cliente = new Cliente("Ana", "Diaz", "ana.diaz@correo.com", "3001112233");
        assertNull(cliente.validar());
    }

    @Test
    void nombreVacioNoEsValido() {
        Cliente cliente = new Cliente("", "Diaz", "ana.diaz@correo.com", "3001112233");
        assertEquals("El nombre es obligatorio", cliente.validar());
    }

    @Test
    void correoSinArrobaNoEsValido() {
        Cliente cliente = new Cliente("Ana", "Diaz", "ana.diazcorreo.com", "3001112233");
        assertEquals("El correo no tiene un formato valido", cliente.validar());
    }

    @Test
    void telefonoConLetrasNoEsValido() {
        Cliente cliente = new Cliente("Ana", "Diaz", "ana.diaz@correo.com", "300ABC2233");
        assertEquals("El telefono debe tener entre 7 y 10 digitos", cliente.validar());
    }
}
