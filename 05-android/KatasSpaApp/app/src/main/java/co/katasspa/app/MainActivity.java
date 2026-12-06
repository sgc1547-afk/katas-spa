package co.katasspa.app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Pantalla principal: lista los servicios del spa consultando GET /api/servicios.
 * La consulta se hace en un hilo secundario para no bloquear la interfaz.
 *
 * @author Juan Sebastian Garzon Martinez
 */
public class MainActivity extends AppCompatActivity {

    private final ExecutorService hilo = Executors.newSingleThreadExecutor();
    private final Handler hiloPrincipal = new Handler(Looper.getMainLooper());

    private TextView textoEstado;
    private ArrayAdapter<String> adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textoEstado = findViewById(R.id.textoEstado);
        ListView listaServicios = findViewById(R.id.listaServicios);
        Button botonAgendar = findViewById(R.id.botonAgendar);

        adaptador = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        listaServicios.setAdapter(adaptador);

        botonAgendar.setOnClickListener(v -> startActivity(new Intent(this, AgendarActivity.class)));
        cargarServicios();
    }

    private void cargarServicios() {
        textoEstado.setText(R.string.cargando);
        hilo.execute(() -> {
            try {
                JSONArray servicios = ApiCliente.listarServicios();
                List<String> filas = new ArrayList<>();
                NumberFormat pesos = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
                pesos.setMaximumFractionDigits(0);
                for (int i = 0; i < servicios.length(); i++) {
                    JSONObject s = servicios.getJSONObject(i);
                    filas.add(s.getString("nombre") + "\n"
                            + pesos.format(s.getDouble("precio")) + " - " + s.getInt("duracionMin") + " min");
                }
                hiloPrincipal.post(() -> {
                    adaptador.clear();
                    adaptador.addAll(filas);
                    textoEstado.setText(getString(R.string.titulo_servicios) + " (" + filas.size() + ")");
                });
            } catch (Exception e) {
                hiloPrincipal.post(() -> textoEstado.setText(R.string.sin_conexion));
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        hilo.shutdown();
    }
}
