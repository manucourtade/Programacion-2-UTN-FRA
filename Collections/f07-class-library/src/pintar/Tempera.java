package pintar;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Tempera {

    private Color color;
    private String marca;
    private int cantidad;


    public Tempera() {
        this(null, "Sin marca", 0);
    }
    public Tempera(Color color) {
        this(color, "Sin marca", 0);
    }
    public Tempera(Color color, String marca) {
        this(color, marca, 0);
    }
    public Tempera(Color color, String marca, int cantidad) {
        this.color = color;
        this.marca = marca;
        this.cantidad = cantidad;
    }
    
    public Color getColor() {
        return color;   
    }
    
    private String mostrar() {
        StringBuilder sb = new StringBuilder("color ");
        sb.append(this.color).append(" marca ").append(this.marca).append(" cantidad ").append(this.cantidad);
        return sb.toString();
    }

    public int getCantidad() {
        return this.cantidad;
    }
    public void setCantidad() {this.cantidad++; }

    public static String mostrar(Tempera t) {
        return t.mostrar();
    }

    public static boolean sonIguales(Tempera t1, Tempera t2) {
        return t1.color == t2.color && t1.marca.equals(t2.marca);
    }

    public static boolean sonDistintos(Tempera t1, Tempera t2) {
        return ! Tempera.sonIguales(t1, t2);
    }

    public static Tempera add(Tempera t1, double newCantidad) {
        t1.cantidad += (int)newCantidad;
        return t1;
    }

}