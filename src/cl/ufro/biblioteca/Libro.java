package cl.ufro.biblioteca;

public class Libro extends Pieza {

    // Atributos específicos de la clase Libro
    private String autor;
    private boolean esDigital; // true para digital, false para físico

    // Constructor que llama al constructor de la clase padre (Pieza)
    public Libro(String titulo, String autor, boolean esDigital) {
        super(titulo);
        this.autor = autor;
        this.esDigital = esDigital;
    }

    // Getters para acceder a los atributos específicos
    public String getAutor() {
        return autor;
    }

    public boolean getEsDigital() {
        return esDigital;
    }
}