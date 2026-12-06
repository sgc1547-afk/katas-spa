package co.katasspa.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Formulario para agendar una cita desde el celular.
 * Registra el cliente (o lo reutiliza por correo) y crea la cita con POST /api/citas.
 *
 * @author Juan Sebastian Garzon Martinez
 */
public class AgendarActivity extends AppCompatActivity {

    private final ExecutorService hilo = Executors.newSingleThreadExecutor();
    private final Handler hiloPrincipal = new Handler(Looper.getMainLooper());
    private final List<Integer> idsServicios = new ArrayList<>();

    private EditText campoNombre;
    private EditText campoApellido;
    private EditText campoCorreo;
    private EditText campoTelefono;
    private EditText campoFecha;
    private EditText campoHora;
    private Spinner listaServicios;
    private TextView textoResultado;
    private Button botonEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agendar);

        campoNombre = findViewById(R.id.campoNombre);
        campoApellido = findViewById(R.id.campoApellido);
        campoCorreo = findViewById(R.id.campoCorreo);
        campoTelefono = findViewById(R.id.campoTelefono);
        campoFecha = findViewById(R.id.campoFecha);
        campoHora = findViewById(R.id.campoHora);
        listaServicios = findViewById(R.id.listaServicios);
        textoResultado = findViewById(R.id.textoResultado);
        botonEnviar = findViewById(R.id.botonEnviar);

        botonEnviar.setOnClickListener(v -> agendar());
        cargarServicios();
    }

    private void cargarServicios() {
        hilo.execute(() -> {
            try {
                JSONArray servicios = ApiCliente.listarServicios();
                List<String> nombres = new ArrayList<>();
                for (int i = 0; i < servicios.length(); i++) {
                    JSONObject s = servicios.getJSONObject(i);
                    idsServicios.add(s.getInt("id"));
                    nombres.add(s.getString("nombre"));
                }
                hiloPrincipal.post(() -> {
                    ArrayAdapter<String> adaptador = new ArrayAdapter<>(this,
                            android.R.layout.simple_spinner_dropdown_item, nombres);
                    listaServicios.setAdapter(adaptador);
                });
            } catch (Exception e) {
                hiloPrincipal.post(() -> textoResultado.setText(R.string.sin_conexion));
            }
        });
    }

    /** Valida los campos en el celular antes de enviarlos. */
    private boolean validar() {
        boolean valido = true;
        if (!texto(campoNombre).matches("[\\p{L} ]{2,80}")) {
            campoNombre.setError("Solo letras");
            valido = false;
        }
        if (!texto(campoApellido).matches("[\\p{L} ]{2,80}")) {
            campoApellido.setError("Solo letras");
            valido = false;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(texto(campoCorreo)).matches()) {
            campoCorreo.setError("Correo no valido");
            valido = false;
        }
        if (!texto(campoTelefono).matches("\\d{7,10}")) {
            campoTelefono.setError("Entre 7 y 10 digitos");
            valido = false;
        }
        if (!texto(campoFecha).matches("\\d{4}-\\d{2}-\\d{2}")) {
            campoFecha.setError("Formato AAAA-MM-DD");
            valido = false;
        }
        if (!texto(campoHora).matches("\\d{2}:\\d{2}")) {
            campoHora.setError("Formato HH:MM");
            valido = false;
        }
        if (idsServicios.isEmpty()) {
            textoResultado.setText(R.string.sin_conexion);
            valido = false;
        }
        return valido;
    }

    private void agendar() {
        if (!validar()) {
            return;
        }
        botonEnviar.setEnabled(false);
        textoResultado.setText("Enviando...");
        final int idServicio = idsServicios.get(listaServicios.getSelectedItemPosition());

        hilo.execute(() -> {
            String resultado;
            try {
                String correo = texto(campoCorreo).toLowerCase();
                JSONArray existentes = ApiCliente.buscarClientePorCorreo(correo);
                int idCliente;
                if (existentes.length() > 0) {
                    idCliente = existentes.getJSONObject(0).getInt("id");
                } else {
                    JSONObject cliente = new JSONObject()
                            .put("nombre", texto(campoNombre))
                            .put("apellido", texto(campoApellido))
                            .put("correo", correo)
                            .put("telefono", texto(campoTelefono));
                    idCliente = ApiCliente.crearCliente(cliente).getInt("id");
                }
                JSONObject cita = new JSONObject()
                        .put("idCliente", idCliente)
                        .put("idServicio", idServicio)
                        .put("fecha", texto(campoFecha))
                        .put("hora", texto(campoHora));
                JSONObject creada = ApiCliente.crearCita(cita);
                resultado = "Cita #" + creada.getInt("id") + " agendada para el "
                        + creada.getString("fecha") + " a las " + creada.getString("hora");
            } catch (Exception e) {
                resultado = "No se pudo agendar: " + e.getMessage();
            }
            final String mensaje = resultado;
            hiloPrincipal.post(() -> {
                textoResultado.setText(mensaje);
                botonEnviar.setEnabled(true);
            });
        });
    }

    private static String texto(EditText campo) {
        CharSequence valor = campo.getText();
        return TextUtils.isEmpty(valor) ? "" : valor.toString().trim();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        hilo.shutdown();
    }
}
