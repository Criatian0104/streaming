package cris.proyect.contenido;
import cris.proyect.contenido.Promocionable;

public class Documental extends Contenido implements Promocionable {
    private String narrador;

    public Documental(String titulo, int duracion, Genero genero) {
        super(titulo, duracion, genero);
    }

    public Documental(String titulo, int duracion, Genero genero, double calificacion, String narrador) {
        super(titulo, duracion, genero, calificacion);
        this.narrador = narrador;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo el documento " + getTitulo() + " narrado por " + getNarrador());
    }

    @Override
    public String promocionar() {
        return "😊 Descubre el documental "+ this.getTitulo() + " narrado por " + narrador + "En crisProyect";
    }

    public String getNarrador() {
        return narrador;
    }
}
