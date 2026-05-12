package excepcion;

public class PeliculaExistenteException extends RuntimeException {
    public PeliculaExistenteException(String titulo) {
        super("El contenido" + titulo + "Ya existe");
    }
}
