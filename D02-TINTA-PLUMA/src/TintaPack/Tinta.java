/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TintaPack;

/**
 *
 * @author court
 */
public class Tinta {
    enum Color {
        ROJO,
        BLANCO,
        AZUL,
        VERDE,
        NEGRO
    }
    private Color color;
    
    enum Tipo {
        COMUN,
        CHINA,
        CON_BRILLITO
    }
    private Tipo tipo;
    
    
    public Tinta(){
        this.color = Color.VERDE;
        this.tipo = Tipo.CHINA;
    }
    
    public Tinta(Color color) {
        this.color = color;
        this.tipo =  Tipo.CHINA;
    }
    
    public Tinta(Color color, Tipo tipo){
        this.color = color;
        this.tipo = tipo;
    }
    
    @Override
    public String toString() {
    return "COLOR: " + color + " - TIPO: " + tipo;
}
    private String mostrar() {
        StringBuilder sb = new StringBuilder("COLOR: ");
        sb.append(color);
        sb.append(" - TIPO: ");
        sb.append(tipo);
        return sb.toString();
    } 
    
    public static String mostrar(Tinta t) {
        return t.mostrar();
    }
    
    public static boolean sonIguales(Tinta t, Tinta t2) {
        return t.equals(t2);
    }
    
    public static boolean sonDistintos(Tinta t, Tinta t2) {
        return (!t.equals(t2));
    }
    
}
