package cl.ufro.biblioteca;

public class Vinilo extends Pieza {

    // Atributos específicos de la clase Vinilo
    private String nombreBanda;
    private String genero;

    // Constructor que llama al constructor de la clase padre (Pieza)
    public Vinilo(String titulo, String nombreBanda, String genero) {
        super(titulo);
        this.nombreBanda = nombreBanda;
        this.genero = genero;
    }

    // Getters para acceder a los atributos específicos
    public String getNombreBanda() {
        return nombreBanda;
    }

    public String getGenero() {
        return genero;
    }
}