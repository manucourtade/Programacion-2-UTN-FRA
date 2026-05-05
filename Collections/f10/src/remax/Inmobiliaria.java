package remax;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Inmobiliaria {

    ArrayList<Propiedad> listaPropiedades;

    public Inmobiliaria() {
        this.listaPropiedades = new ArrayList<>();
    }
    public void agegarPropiedades(String domicilio, double precio, Tipo tipo) {
        listaPropiedades.add(new Propiedad(domicilio, precio, tipo));
    }
        
            

    public double promedioPrecio() {
        double suma = 0;
        for(Propiedad p : listaPropiedades) suma += p.precio;
        return suma / listaPropiedades.size();
    }
        

    public ArrayList<Propiedad> propiedadesMasEconomicas() {
        double promedioPropiedades = promedioPrecio();
        ArrayList<Propiedad> listaPropEconomicas = new ArrayList<>();
        for (Propiedad p : listaPropiedades) if (p.precio < promedioPropiedades) listaPropEconomicas.add(p);
        return listaPropEconomicas;
    }
    
    public String mostrar() {
        StringBuilder sb = new StringBuilder();
        for (Propiedad p : listaPropiedades) {
            sb.append("Domicilio: ").append(p.domicilio);
            sb.append(" - Precio: ").append(p.precio);
            sb.append(" Tipo: ").append(p.tipo).append("\n");
        }
         return sb.toString();
    }
        

    public void cantidadDePropiedadesSegunTipo(Tipo tipo) {
        int suma = 0;
        for (Propiedad p : listaPropiedades) {
            if (p.tipo == tipo) suma++;
        }
        System.out.println("Cantidad de " + tipo + ": " + suma);
    } 
    
}
        
    
            
            
            
