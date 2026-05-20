
package peliculas.modelo;

public interface ICatalogoPeliculas {
    void insertarPelicula(Pelicula nombre);
    void listarPelicula();
    void buscarPelicula(String nombrePelicula);
}
