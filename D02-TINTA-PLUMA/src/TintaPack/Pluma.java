/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TintaPack;

/**
 *
 * @author court
 */
public class Pluma {
    private String marca;
    private Tinta tinta;
    private int cantidad;
    
    public Pluma() {
        this.marca = "Sin marca";
        this.tinta = null;
        this.cantidad = 1;
    }
    public Pluma(String marca) {
        this.marca = marca;
        this.tinta = null;
        this.cantidad = 1;
    }
    public Pluma(String marca, Tinta tinta) {
        this.marca = marca;
        this.tinta = tinta;
        this.cantidad = 1;
    }
    public Pluma(String marca, Tinta tinta, int cantidad) {
        this.marca = marca;
        this.tinta = tinta;
        this.cantidad = cantidad;
    }
    
    public String mostrar() {
        StringBuilder sb = new StringBuilder("Marca: ");
        sb.append(marca);
        sb.append(" - Tinta: ");
        sb.append(tinta);
        sb.append(" - Cantidad: ");
        sb.append(cantidad);
        return sb.toString();
    }
    
    public static boolean sonIguales(Pluma p, Tinta t) {
        return p.tinta.equals(t);
    }
    
    public static boolean sonDistintos(Pluma p, Tinta t) {
        return (!p.tinta.equals(t));
    }
    
    public static Pluma add(Pluma p, Tinta t) {
        if (Pluma.sonIguales(p, t)) {
            System.out.println("Agrego una pluma, actualmente tiene " + p.cantidad);
            p.cantidad++;
        }
        return p;
    }
    
     public static Pluma remove(Pluma p, Tinta t) {
         if (p.cantidad == 0) {
             System.out.println("Se quedo sin Plumas para quitar");
             return p;
         } else if (Pluma.sonIguales(p, t)) {
            p.cantidad--;
             System.out.println("Le quedan " + p.cantidad + " plumas");
        }
        return p;
    }

}
