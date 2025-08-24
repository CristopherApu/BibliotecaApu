package cl.ufro.biblioteca;

public abstract class Pieza {
    
    // Atributos comunes a libros y vinilos
    private String titulo;
    private boolean estaPrestado;

    // Constructor para inicializar el título
    public Pieza(String titulo) {
        this.titulo = titulo;
        this.estaPrestado = false; // Por defecto, no está prestada
    }

    // Métodos para manejar el estado del préstamo
    public void prestar() {
        this.estaPrestado = true;
    }

    public void devolver() {
        this.estaPrestado = false;
    }

    // Getters para acceder a los atributos
    public String getTitulo() {
        return titulo;
    }

    public boolean getEstaPrestado() {
        return estaPrestado;
    }
}