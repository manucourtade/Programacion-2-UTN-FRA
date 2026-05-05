package agendas;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Agenda {

    private ArrayList<Persona> listaPersonas = new ArrayList();
    public Agenda() {
        listaPersonas = new ArrayList<>();
    }


   
    
    public String listarPersonas() {
        StringBuilder sb = new StringBuilder();
        for (Persona p : listaPersonas) {
            sb.append("DNI ").append(p.dni);
            sb.append(" - NOMBRE ").append(p.nombre);
            sb.append(" - APELLIDO ").append(p.apellido);
            sb.append(" - DOMICILIO ").append(p.domicilio).append("\n");
        }
        return sb.toString();
    }

    public Persona devolverUltimo() {
        return listaPersonas.get(listaPersonas.size() - 1);
    }

    public Persona buscarPersona(String dni) {
        for (int i = 0; i < listaPersonas.size(); i++) {
            if (listaPersonas.get(i).dni.equals(dni)) return listaPersonas.get(i);
        }
        return null;
    }

    public boolean agregarPersona(String dni, String nombre, String apellido, String domicilio) {
        if (buscarPersona(dni) != null) return false;
            listaPersonas.add(new Persona(dni, nombre, apellido, domicilio));
            return true;
    }

    public Persona removerPersona(String dni) {
        Persona personaBuscada = buscarPersona(dni);
        if (listaPersonas.contains(personaBuscada)) {
            listaPersonas.remove(personaBuscada);
            return personaBuscada;
            
        }
        return null;
    }

    public boolean modificarDomicilio(String dni, String domicilio) {
        for (int i = 0; i < listaPersonas.size(); i++) {
            if (listaPersonas.get(i).dni.equals(dni)) {
                listaPersonas.get(i).domicilio = domicilio;
                return true;
            }
        }
        return false;
                
    }
            

    public ArrayList obtenerPorBarrio(String barrio) {
        ArrayList<Persona> barrioArray = new ArrayList<>();
        for (int i = 0; i < listaPersonas.size(); i++) {
            if (listaPersonas.get(i).domicilio.contains(barrio)) {
                barrioArray.add(listaPersonas.get(i));
            }
        }
        return barrioArray;
    }

    public void vaciar() {
        for (int i = 0; i < listaPersonas.size(); i++) {
            listaPersonas.remove(i);
        }
    }

}