package cris.proyect.Plataforma;

import cris.proyect.contenido.*;
import cris.proyect.util.FileUtils;
import excepcion.PeliculaExistenteException;

import javax.swing.text.Document;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Plataforma {

    private String nombre;
    private List<Contenido> contenido;
    private Map<String, Integer> visualizaciones;

    public Plataforma(String nombre) {
        this.nombre = nombre;
        this.contenido = new ArrayList<>();
        this.visualizaciones = new HashMap<>();
    }

    public void agregar(Contenido elemento) {
        Contenido contenido = this.buscarPorTitulo(elemento.getTitulo());
        if (contenido != null) {
            throw new PeliculaExistenteException(elemento.getTitulo());
        }
        FileUtils.escribirContenido(elemento);
        this.contenido.add(elemento);
    }

    public void reproducir(Contenido contenido) {
        int conteoActual = visualizaciones.getOrDefault(contenido.getTitulo(), 0);
        System.out.println(contenido.getTitulo() + " Ha sido reproducido " + conteoActual + " veces");
        this.contarVisualizacion(contenido);
        contenido.reproducir();
    }

    private void contarVisualizacion(Contenido contenido) {
        int conteoActual = visualizaciones.getOrDefault(contenido.getTitulo(), 0);
        visualizaciones.put(contenido.getTitulo(), conteoActual + 1);
    }

    public void eliminar(Contenido elemento) {
        this.contenido.remove(elemento);
    }

    public List<String> getTitulos() {
        List<String> titulos = new ArrayList<>();
        for (Contenido contenido : this.contenido) {
            titulos.add(contenido.getTitulo());
        }
        return titulos;
    }

    public List<ResumenContenido> getResumen() {
        List<ResumenContenido> resumenes = new ArrayList<>();
        for (Contenido contenido : this.contenido) {
            int duracion = (int) contenido.getDuracion();
            resumenes.add(new ResumenContenido(contenido.getTitulo(), duracion, contenido.getGenero()));
        }
        return resumenes;
    }

    public Contenido buscarPorTitulo(String titulo) {
        for (Contenido contenido : this.contenido) {
            if (contenido.getTitulo().equalsIgnoreCase(titulo)) {
                return contenido;
            }
        }
        return null;
    }

    public List<Contenido> buscarPorGenero(Genero genero) {
        List<Contenido> contenidos = new ArrayList<>();
        for (Contenido contenido : this.contenido) {
            if (contenido.getGenero().equals(genero)) {
                contenidos.add(contenido);
            }
        }
        return contenidos;
    }

    public List<Contenido> getPopulares(int cantidad) {
        List<Contenido> contenidos = new ArrayList<>(contenido);
        contenidos.sort(Comparator.comparingDouble(Contenido::getCalificacion).reversed());
        int limite = Math.min(cantidad, contenidos.size());
        return contenidos.subList(0, limite);
    }

    public List<Pelicula> getPeliculas() {
        return contenido.stream()
                .filter(contenido -> contenido instanceof Pelicula)
                .map(contenidoFiltrado -> (Pelicula) contenidoFiltrado)
                .toList();
    }

    public List<Documental> getDocumentales() {
        return contenido.stream()
                .filter(contenido -> contenido instanceof Documental)
                .map(contenidoFiltrado -> (Documental) contenidoFiltrado)
                .toList();
    }

    public List<Promocionable> getContenidoPromocionable() {
        return contenido.stream()
                .filter(contenido -> contenido instanceof Promocionable)
                .map(contenidoProm -> (Promocionable) contenidoProm)
                .toList();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Contenido> getContenido() {
        return contenido;
    }

    public long getDuracionTotal() {
        long duracionTotal = 0;
        for (Contenido contenido : this.contenido) {
            duracionTotal += contenido.getDuracion();
        }
        return duracionTotal;
    }
}