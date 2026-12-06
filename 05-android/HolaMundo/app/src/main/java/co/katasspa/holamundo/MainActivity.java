package co.katasspa.holamundo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Primera aplicacion Android: muestra un mensaje de bienvenida.
 *
 * @author Juan Sebastian Garzon Martinez
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView mensaje = findViewById(R.id.textoMensaje);
        Button boton = findViewById(R.id.botonSaludar);

        boton.setOnClickListener(v -> {
            mensaje.setText(R.string.mensaje_saludo);
            Toast.makeText(this, R.string.mensaje_toast, Toast.LENGTH_SHORT).show();
        });
    }
}
