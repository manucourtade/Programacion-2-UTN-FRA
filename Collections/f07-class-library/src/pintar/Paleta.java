package pintar;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Paleta {

    private ArrayList<Tempera> colores;
    private int cantidadMaximaColores;
    Tempera sinNombre;
    
    public Paleta() {
        this.cantidadMaximaColores = 0;
    }
    public Paleta(int cantidadMaximaColores) {
        this.cantidadMaximaColores = cantidadMaximaColores;
        this.colores = new ArrayList<>();
    }

    public void mostrar() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < colores.size(); i++) {
            sb.append("Paleta ");
            sb.append(this.colores.get(i));
            sb.append(" - Max Colores: ").append(this.cantidadMaximaColores);
            sb.append(Tempera.mostrar(sinNombre));
        
        }
        System.out.println(sb.toString());
    }

    private int obtenerIndice() {
        for (int i = 0; i < colores.size(); i++) {
            if (colores.get(i) == null) return i;
        }
        return -1;
    }

    private int obtenerIndice(Tempera t) {
        for (int i = 0; i < colores.size(); i++) {
            if (colores.get(i) == t) return i;
        }
        return -1;
        
    }

    public static boolean sonIguales(Paleta p, Tempera t) {
        for (int i = 0; i < p.colores.size(); i++) {
            if (p.colores.get(i) != null && p.colores.get(i).equals(t.getColor())) {
                return true;
            }
        }
        return false;
    }

    public static boolean sonDistintos(Paleta p, Tempera t) {
        return ! Paleta.sonIguales(p, t);
    }

    public static Paleta add(Paleta p, Tempera t) {
        if (Paleta.sonIguales(p, t)) {
            t.setCantidad();
            return p;
            }
        
        int i = p.obtenerIndice();
        p.colores.add(t);
        return p;   
    }
            
    public static Paleta add(Paleta p, Paleta p2) {
        for (int i = 0; i < p.colores.size(); i++) {
            if (p.colores.get(i) != null && p.colores.get(i).equals(p2.colores.get(i)));
        }
        return p;
    }

    public static Paleta remove(Paleta p, Tempera t) {
        if (Paleta.sonIguales(p, t)) {
            p.cantidadMaximaColores--;
            if (p.cantidadMaximaColores <= 0) {
                int i = p.obtenerIndice(t);
                p.colores.remove(i);
            }
        }
        return p;
    }
}