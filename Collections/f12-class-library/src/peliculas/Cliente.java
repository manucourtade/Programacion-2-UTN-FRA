package peliculas;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Cliente {
    public String dni;
    public String nombre;
    public Servicio suscripcion;
    public ArrayList<String> peliculas;
    public double saldo;

    public Cliente(String dni, String nombre, Servicio suscripcion) {
        this.dni = dni;
        this.nombre = nombre;
        this.suscripcion = suscripcion;
        this.peliculas = new ArrayList<>();
    }

    public String obtenerSaldo() {
        if (saldo > 0) return nombre + " ADEUDA: " + saldo;
        return null;
    }

    public ArrayList<String> agregarPelicula(String nombrePelicula) {
        if (!peliculas.contains(nombrePelicula)) {
            peliculas.add(nombrePelicula);
        }
        return peliculas;
    }
}