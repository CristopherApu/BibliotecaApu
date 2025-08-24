package cl.ufro.biblioteca;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;

public class AgregaLibro extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.agrega_libro);

        final EditText etTitulo = (EditText) findViewById(R.id.et_titulo_libro);
        final EditText etAutor = (EditText) findViewById(R.id.et_autor_libro);
        final Switch swDigital = (Switch) findViewById(R.id.sw_es_digital);
        Button btnGuardar = (Button) findViewById(R.id.btn_guardar_libro);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String titulo = etTitulo.getText().toString();
                String autor = etAutor.getText().toString();
                boolean esDigital = swDigital.isChecked();

                // 1. Crear un nuevo objeto Libro
                Libro nuevoLibro = new Libro(titulo, autor, esDigital);

                // 2. Obtener la única instancia de la Biblioteca y agregar el libro
                Biblioteca miBiblioteca = Biblioteca.getInstancia();
                miBiblioteca.agregarLibro(nuevoLibro);

                // Opcional: Mostrar un mensaje de confirmación
                Log.d("AgregaLibro", "Libro guardado: " + nuevoLibro.getTitulo());

                // 3. Cerrar la actividad y volver a la pantalla principal
                finish();
            }
        });
    }
}