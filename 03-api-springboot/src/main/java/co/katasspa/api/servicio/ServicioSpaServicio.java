package co.katasspa.api.servicio;

import co.katasspa.api.dto.ServicioRequest;
import co.katasspa.api.excepcion.RecursoNoEncontradoException;
import co.katasspa.api.modelo.Servicio;
import co.katasspa.api.repositorio.ServicioRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Logica de negocio del catalogo de servicios del spa.
 *
 * @author Juan Sebastian Garzon Martinez
 */
@Service
public class ServicioSpaServicio {

    private final ServicioRepositorio servicioRepositorio;

    public ServicioSpaServicio(ServicioRepositorio servicioRepositorio) {
        this.servicioRepositorio = servicioRepositorio;
    }

    public List<Servicio> listar(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            return servicioRepositorio.findAll();
        }
        return servicioRepositorio.findByCategoriaIgnoreCaseOrderByNombre(categoria.trim());
    }

    public Servicio buscar(Integer id) {
        return servicioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el servicio con id " + id));
    }

    public Servicio crear(ServicioRequest datos) {
        Servicio servicio = new Servicio();
        copiar(datos, servicio);
        return servicioRepositorio.save(servicio);
    }

    public Servicio actualizar(Integer id, ServicioRequest datos) {
        Servicio servicio = buscar(id);
        copiar(datos, servicio);
        return servicioRepositorio.save(servicio);
    }

    public void eliminar(Integer id) {
        servicioRepositorio.delete(buscar(id));
    }

    private void copiar(ServicioRequest datos, Servicio servicio) {
        servicio.setNombre(datos.nombre().trim());
        servicio.setDescripcion(datos.descripcion().trim());
        servicio.setCategoria(datos.categoria().trim());
        servicio.setPrecio(datos.precio());
        servicio.setDuracionMin(datos.duracionMin());
    }
}
