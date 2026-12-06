package co.katasspa.web.util;

/**
 * Escapa texto antes de mostrarlo en las paginas JSP para evitar ataques XSS.
 *
 * @author Juan Sebastian Garzon Martinez
 */
public final class Html {

    private Html() {
    }

    public static String escapar(Object valor) {
        if (valor == null) {
            return "";
        }
        return valor.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
