package co.katasspa.app;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Cliente HTTP sencillo para la API REST de Katas Spa.
 * 10.0.2.2 es la direccion con la que el emulador de Android llega al computador.
 * En un celular real se cambia por la IP del computador (ej. 192.168.1.10).
 *
 * @author Juan Sebastian Garzon Martinez
 */
public final class ApiCliente {

    public static final String URL_BASE = "http://10.0.2.2:8081/api";

    private ApiCliente() {
    }

    public static JSONArray listarServicios() throws IOException, JSONException {
        return new JSONArray(peticion("GET", "/servicios", null));
    }

    public static JSONArray buscarClientePorCorreo(String correo) throws IOException, JSONException {
        String ruta = "/clientes?correo=" + URLEncoder.encode(correo, "UTF-8");
        return new JSONArray(peticion("GET", ruta, null));
    }

    public static JSONObject crearCliente(JSONObject cliente) throws IOException, JSONException {
        return new JSONObject(peticion("POST", "/clientes", cliente.toString()));
    }

    public static JSONObject crearCita(JSONObject cita) throws IOException, JSONException {
        return new JSONObject(peticion("POST", "/citas", cita.toString()));
    }

    private static String peticion(String metodo, String ruta, String cuerpo) throws IOException {
        HttpURLConnection conexion = (HttpURLConnection) new URL(URL_BASE + ruta).openConnection();
        conexion.setRequestMethod(metodo);
        conexion.setConnectTimeout(8000);
        conexion.setReadTimeout(8000);
        conexion.setRequestProperty("Accept", "application/json");
        if (cuerpo != null) {
            conexion.setDoOutput(true);
            conexion.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            try (OutputStream salida = conexion.getOutputStream()) {
                salida.write(cuerpo.getBytes(StandardCharsets.UTF_8));
            }
        }
        int codigo = conexion.getResponseCode();
        InputStream entrada = codigo < 400 ? conexion.getInputStream() : conexion.getErrorStream();
        String respuesta = leer(entrada);
        conexion.disconnect();
        if (codigo >= 400) {
            throw new IOException(mensajeDeError(respuesta));
        }
        return respuesta;
    }

    /** Extrae el mensaje que envia la API en caso de error. */
    private static String mensajeDeError(String respuesta) {
        try {
            JSONObject json = new JSONObject(respuesta);
            if (json.has("errores")) {
                JSONObject errores = json.getJSONObject("errores");
                return errores.getString(errores.keys().next());
            }
            return json.optString("mensaje", "Error en la peticion");
        } catch (JSONException e) {
            return "Error en la peticion";
        }
    }

    private static String leer(InputStream entrada) throws IOException {
        if (entrada == null) {
            return "";
        }
        StringBuilder texto = new StringBuilder();
        try (BufferedReader lector = new BufferedReader(new InputStreamReader(entrada, StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                texto.append(linea);
            }
        }
        return texto.toString();
    }
}
