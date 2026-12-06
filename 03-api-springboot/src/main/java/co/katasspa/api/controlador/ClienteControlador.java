package co.katasspa.api.controlador;

import co.katasspa.api.dto.ClienteRequest;
import co.katasspa.api.modelo.Cliente;
import co.katasspa.api.servicio.ClienteServicio;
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
 * CRUD de clientes: /api/clientes  (filtro opcional ?correo=)
 *
 * @author Juan Sebastian Garzon Martinez
 */
@RestController
@RequestMapping("/api/clientes")
public class ClienteControlador {

    private final ClienteServicio clienteServicio;

    public ClienteControlador(ClienteServicio clienteServicio) {
        this.clienteServicio = clienteServicio;
    }

    @GetMapping
    public List<Cliente> listar(@RequestParam(required = false) String correo) {
        return clienteServicio.listar(correo);
    }

    @GetMapping("/{id}")
    public Cliente buscar(@PathVariable Integer id) {
        return clienteServicio.buscar(id);
    }

    @PostMapping
    public ResponseEntity<Cliente> crear(@Valid @RequestBody ClienteRequest datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteServicio.crear(datos));
    }

    @PutMapping("/{id}")
    public Cliente actualizar(@PathVariable Integer id, @Valid @RequestBody ClienteRequest datos) {
        return clienteServicio.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        clienteServicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
