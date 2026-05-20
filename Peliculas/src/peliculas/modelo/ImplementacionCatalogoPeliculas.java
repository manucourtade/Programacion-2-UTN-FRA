
package peliculas.modelo;

import java.util.ArrayList;



public class ImplementacionCatalogoPeliculas implements ICatalogoPeliculas {
    private final ArrayList<String> listaPeliculas;
    
    public ImplementacionCatalogoPeliculas() {
        this.listaPeliculas = new ArrayList<>();
    }
    
    
    
    @Override
    public void insertarPelicula(Pelicula nombre) {
       this.listaPeliculas.add(nombrePelicula.ToString())
    }

    @Override
    public void listarPelicula() {
       JOptionPane.showMessageDialog(null,
               this.listaPeliculas,
               "Lista de peliculas",
               3);
    }

    @Override
    public void buscarPelicula(String nombrePelicula) {
        String resultado = null;
        for(var pelicula: this.listaPeliculas){
            if(pelicula.equals(nombrePelicula)){
                resultado = pelicula;
                break;
                
            }else{
                resultado = pelicula;
            }
        }
        
        if (nombrePelicula.equals(resultado)){
            JOptionPane.showMessageDialog(
            null,
            "Resultado ->" + resultado,
            "BUSCAR PELICULA",
            2);
        } else{
              JOptionPane.showMessageDialog(
              null,
              "No se encontro la pelicula ->" + nombrePelicula,
              "BUSCAR PELICULA",
              2); 
        }
    }

    
}
