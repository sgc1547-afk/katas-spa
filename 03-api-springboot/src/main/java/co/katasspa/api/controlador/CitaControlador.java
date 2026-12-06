package co.katasspa.api.controlador;

import co.katasspa.api.dto.CitaRequest;
import co.katasspa.api.dto.CitaResponse;
import co.katasspa.api.dto.EstadoRequest;
import co.katasspa.api.servicio.CitaServicio;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

/**
 * Agendamiento de citas: /api/citas
 * Filtros opcionales: ?fecha=2026-12-15  o  ?idCliente=1
 *
 * @author Juan Sebastian Garzon Martinez
 */
@RestController
@RequestMapping("/api/citas")
public class CitaControlador {

    private final CitaServicio citaServicio;

    public CitaControlador(CitaServicio citaServicio) {
        this.citaServicio = citaServicio;
    }

    @GetMapping
    public List<CitaResponse> listar(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) Integer idCliente) {
        return citaServicio.listar(fecha, idCliente);
    }

    @GetMapping("/{id}")
    public CitaResponse buscar(@PathVariable Integer id) {
        return citaServicio.buscar(id);
    }

    @PostMapping
    public ResponseEntity<CitaResponse> crear(@Valid @RequestBody CitaRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(citaServicio.crear(datos));
    }

    @PutMapping("/{id}")
    public CitaResponse actualizar(@PathVariable Integer id, @Valid @RequestBody CitaRequest datos) {
        return citaServicio.actualizar(id, datos);
    }

    @PatchMapping("/{id}/estado")
    public CitaResponse cambiarEstado(@PathVariable Integer id, @Valid @RequestBody EstadoRequest datos) {
        return citaServicio.cambiarEstado(id, datos.estado());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        citaServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
