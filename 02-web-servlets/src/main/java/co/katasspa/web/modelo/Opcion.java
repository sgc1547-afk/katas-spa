package co.katasspa.web.modelo;

/**
 * Par id - texto usado para llenar las listas desplegables (clientes y servicios).
 *
 * @author Juan Sebastian Garzon Martinez
 */
public class Opcion {

    private final int id;
    private final String texto;

    public Opcion(int id, String texto) {
        this.id = id;
        this.texto = texto;
    }

    public int getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }
}
