package co.katasspa.api.controlador;

import co.katasspa.api.modelo.Personal;
import co.katasspa.api.repositorio.PersonalRepositorio;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Consulta del personal activo: GET /api/personal
 *
 * @author Juan Sebastian Garzon Martinez
 */
@RestController
@RequestMapping("/api/personal")
public class PersonalControlador {

    private final PersonalRepositorio personalRepositorio;

    public PersonalControlador(PersonalRepositorio personalRepositorio) {
        this.personalRepositorio = personalRepositorio;
    }

    @GetMapping
    public List<Personal> listar() {
        return personalRepositorio.findByActivoTrueOrderByNombre();
    }
}
