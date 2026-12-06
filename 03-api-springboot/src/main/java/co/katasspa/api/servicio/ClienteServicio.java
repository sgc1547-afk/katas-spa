package co.katasspa.api.servicio;

import co.katasspa.api.dto.ClienteRequest;
import co.katasspa.api.excepcion.RecursoNoEncontradoException;
import co.katasspa.api.excepcion.ReglaNegocioException;
import co.katasspa.api.modelo.Cliente;
import co.katasspa.api.repositorio.ClienteRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Logica de negocio de clientes.
 *
 * @author Juan Sebastian Garzon Martinez
 */
@Service
public class ClienteServicio {

    private final ClienteRepositorio clienteRepositorio;

    public ClienteServicio(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }

    /** Lista todos los clientes o, si se envia un correo, solo el cliente con ese correo. */
    public List<Cliente> listar(String correo) {
        if (correo == null || correo.isBlank()) {
            return clienteRepositorio.findAll();
        }
        return clienteRepositorio.findByCorreo(correo.trim().toLowerCase()).stream().toList();
    }

    public Cliente buscar(Integer id) {
        return clienteRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el cliente con id " + id));
    }

    public Cliente crear(ClienteRequest datos) {
        String correo = datos.correo().trim().toLowerCase();
        if (clienteRepositorio.existsByCorreo(correo)) {
            throw new ReglaNegocioException("Ya existe un cliente con el correo " + correo);
        }
        Cliente cliente = new Cliente();
        copiar(datos, cliente);
        return clienteRepositorio.save(cliente);
    }

    public Cliente actualizar(Integer id, ClienteRequest datos) {
        Cliente cliente = buscar(id);
        String correo = datos.correo().trim().toLowerCase();
        if (clienteRepositorio.existsByCorreoAndIdNot(correo, id)) {
            throw new ReglaNegocioException("Ya existe otro cliente con el correo " + correo);
        }
        copiar(datos, cliente);
        return clienteRepositorio.save(cliente);
    }

    public void eliminar(Integer id) {
        clienteRepositorio.delete(buscar(id));
    }

    private void copiar(ClienteRequest datos, Cliente cliente) {
        cliente.setNombre(datos.nombre().trim());
        cliente.setApellido(datos.apellido().trim());
        cliente.setCorreo(datos.correo().trim().toLowerCase());
        cliente.setTelefono(datos.telefono().trim());
    }
}
