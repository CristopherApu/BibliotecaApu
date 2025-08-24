package cl.ufro.biblioteca;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class AgregaVinilo extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.agrega_vinilo);

        final EditText etTitulo = (EditText) findViewById(R.id.et_titulo_vinilo);
        final EditText etBanda = (EditText) findViewById(R.id.et_banda_vinilo);
        final EditText etGenero = (EditText) findViewById(R.id.et_genero_vinilo);
        Button btnGuardar = (Button) findViewById(R.id.btn_guardar_vinilo);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String titulo = etTitulo.getText().toString();
                String banda = etBanda.getText().toString();
                String genero = etGenero.getText().toString();
                
                // 1. Crear un nuevo objeto Vinilo
                Vinilo nuevoVinilo = new Vinilo(titulo, banda, genero);

                // 2. Obtener la única instancia de la Biblioteca y agregar el vinilo
                Biblioteca miBiblioteca = Biblioteca.getInstancia();
                miBiblioteca.agregarVinilo(nuevoVinilo);
                
                // Opcional: Mostrar un mensaje de confirmación
                Log.d("AgregaVinilo", "Vinilo guardado: " + nuevoVinilo.getTitulo());

                // 3. Cerrar la actividad y volver a la pantalla principal
                finish();
            }
        });
    }
}