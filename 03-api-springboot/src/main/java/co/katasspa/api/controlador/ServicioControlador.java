package co.katasspa.api.controlador;

import co.katasspa.api.dto.ServicioRequest;
import co.katasspa.api.modelo.Servicio;
import co.katasspa.api.servicio.ServicioSpaServicio;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * CRUD del catalogo de servicios: /api/servicios  (filtro opcional ?categoria=Masajes)
 *
 * @author Juan Sebastian Garzon Martinez
 */
@RestController
@RequestMapping("/api/servicios")
public class ServicioControlador {

    private final ServicioSpaServicio servicioSpaServicio;

    public ServicioControlador(ServicioSpaServicio servicioSpaServicio) {
        this.servicioSpaServicio = servicioSpaServicio;
    }

    @GetMapping
    public List<Servicio> listar(@RequestParam(required = false) String categoria) {
        return servicioSpaServicio.listar(categoria);
    }

    @GetMapping("/{id}")
    public Servicio buscar(@PathVariable Integer id) {
        return servicioSpaServicio.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Servicio> crear(@Valid @RequestBody ServicioRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicioSpaServicio.crear(datos));
    }

    @PutMapping("/{id}")
    public Servicio actualizar(@PathVariable Integer id, @Valid @RequestBody ServicioRequest datos) {
        return servicioSpaServicio.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        servicioSpaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
