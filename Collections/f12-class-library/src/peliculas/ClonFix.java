package peliculas;
import java.util.ArrayList;
import java.util.HashMap;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class ClonFix {
    HashMap<String, ArrayList> pelis = new HashMap<>();

    public HashMap<String, ArrayList> agregarRegistros(String dni, ArrayList peliculas) {
        if (!pelis.containsKey(dni)) pelis.put(dni, peliculas);
        return pelis;
    }

    public String verPelicula(Cliente c, String peli) {
        String msg = "";
        if (!pelis.containsKey(c.dni))           msg = "CLIENTE_INEXISTENTE";
        else if (!pelis.get(c.dni).contains(peli)) msg = "CONTENIDO_INEXISTENTE";
        else if (c.obtenerSaldo() != null)          msg = "CLIENTE_DEUDOR";
        else if (c.suscripcion == Servicio.PREMIUM)  msg = "CONTENIDO_NO_DISPONIBLE";
        else {
            c.agregarPelicula(peli);
            msg = "ALQUILER_OK";
        }
        return msg;
    }

    public void darDeBaja(String dni) {
        pelis.remove(dni);
    }
}