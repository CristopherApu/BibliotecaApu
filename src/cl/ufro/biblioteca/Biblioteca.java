package cl.ufro.biblioteca;

import java.util.ArrayList;
import java.util.List;

import android.util.Log;

public class Biblioteca {

    // Instancia estática de la clase
    private static Biblioteca instancia;

    private List<Libro> libros;
    private List<Vinilo> vinilos;

    private Biblioteca() {
    	this.libros = new ArrayList<Libro>();
    	this.vinilos = new ArrayList<Vinilo>();
    }

    // Método estático para obtener la única instancia de la clase
    public static Biblioteca getInstancia() {
        if (instancia == null) {
            instancia = new Biblioteca();
        }
        return instancia;
    }

    // Métodos para agregar piezas a la biblioteca
    public void agregarLibro(Libro nuevoLibro) {
        this.libros.add(nuevoLibro);
    }

    public void agregarVinilo(Vinilo nuevoVinilo) {
        this.vinilos.add(nuevoVinilo);
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public List<Vinilo> getVinilos() {
        return vinilos;
    }
    public void mostrarColeccion() {
        Log.d("Biblioteca", "--- MI COLECCIÓN ---");
        
        Log.d("Biblioteca", "--- Libros ---");
        if (libros.isEmpty()) {
            Log.d("Biblioteca", "No hay libros en la colección.");
        } else {
            for (Libro libro : libros) {
                Log.d("Biblioteca", "Título: " + libro.getTitulo() + ", Autor: " + libro.getAutor());
            }
        }
        
        Log.d("Biblioteca", "--- Vinilos ---");
        if (vinilos.isEmpty()) {
            Log.d("Biblioteca", "No hay vinilos en la colección.");
        } else {
            for (Vinilo vinilo : vinilos) {
                Log.d("Biblioteca", "Título: " + vinilo.getTitulo() + ", Banda: " + vinilo.getNombreBanda());
            }
        }
    }
}