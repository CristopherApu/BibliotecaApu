package cl.ufro.biblioteca;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Encontrar los botones por su ID del archivo XML
        Button btnAgregar = (Button) findViewById(R.id.btn_agregar_pieza);
        Button btnModificar = (Button) findViewById(R.id.btn_modificar_pieza);
        Button btnBuscar = (Button) findViewById(R.id.btn_buscar);

        // 2. Asignar un "oyente de clics" (OnClickListener) a cada botón
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Aquí iría el código para agregar una nueva pieza
                // Por ahora, solo mostraremos un mensaje en el log
                Log.d("MainActivity", "Botón 'Agregar Pieza' presionado.");
            }
        });

        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final CharSequence[] opciones = {"Libro", "Vinilo"};

                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Selecciona el tipo de pieza a agregar");
                builder.setItems(opciones, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int item) {
                        if (opciones[item].equals("Libro")) {
                            Intent intent = new Intent(MainActivity.this, AgregaLibro.class);
                            startActivity(intent);
                        } else if (opciones[item].equals("Vinilo")) {
                            Intent intent = new Intent(MainActivity.this, AgregaVinilo.class);
                            startActivity(intent);
                        }
                    }
                });
                builder.show();
            }
        });

        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Obtener la instancia de la Biblioteca
                Biblioteca miBiblioteca = Biblioteca.getInstancia();
                
                // Llamar al método para mostrar la colección
                miBiblioteca.mostrarColeccion();
            }
        });
    }
}