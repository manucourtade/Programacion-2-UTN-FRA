/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package D02Package;

/**
 *
 * @author court
 */
public class Tinta {
    Color color; 
    Tipo tipo; 
    
    // CONSTRUCTORES SOBRECARGADOS
    public Tinta() {
        this.color = Color.VERDE;
        this.tipo = Tipo.CHINA;
    }
    
    public Tinta(Color color) {
        this();
        this.color = color;
    }
    
    public Tinta(Color color, Tipo tipo) {
        this(color);
        this.tipo = tipo;
    }

    // GETTERS & SETTERS
    public void setColor(Color color) {    
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public Tipo getTipo() {
        return tipo;
    }
    public void setTipo(Tipo tipo) {    
        this.tipo = tipo;
    }
    public void setColorTipo(Color color, Tipo tipo) { //CAMBIAR AMBOS VALORES
        this.color = color;
        this.tipo = tipo;
    }

    // METODO INSTANCIA
    private String mostrar() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.color);
        sb.append(" tipo ");
        sb.append(this.tipo);
        return sb.toString();
    }
    
    // METODOS DE CLASE
    public static String mostrar(Tinta t) {
        return t.mostrar();
    }
    
    public static boolean sonIguales(Tinta t1, Tinta t2) {
         return t1.color == t2.color && t1.tipo == t2.tipo;
    }
    
    public static boolean sonDistintos(Tinta t1, Tinta t2) {
        return !Tinta.sonIguales(t1, t2);
    }
    
    
    
    
}
