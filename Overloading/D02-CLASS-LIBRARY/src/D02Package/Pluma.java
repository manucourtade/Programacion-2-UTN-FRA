/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package D02Package;

/**
 *
 * @author court
 */
public class Pluma {
    // Atributos privados
    private String marca;
    private Tinta tinta;
    private int cantidad;
    
    // Constructores sobrecargados
    public Pluma() {
        this("Sin marca", null, 1);
    }

    public Pluma(String marca) {
        this(marca, null, 1);
    }

    public Pluma(String marca, Tinta tinta) {
        this(marca, tinta, 1);
    }

    public Pluma(String marca, Tinta tinta, int cantidad) {
        this.marca = marca;
        this.tinta = tinta;
        this.cantidad = cantidad;
    }
    // GETTERS & SETTERS

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Tinta getTinta() {
        return tinta;
    }

    public void setTinta(Tinta tinta) {
        this.tinta = tinta;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public void setMarcaTintaCantidad(String marca, Tinta tinta, int cantidad) {
        this.marca = marca;
        this.tinta = tinta;
        this.cantidad = cantidad;
    }
    
    // METODO DE INSTANCIA
    public String mostrar() {
        StringBuilder sb = new StringBuilder("MARCA: ");
        sb.append(this.marca);
        sb.append(" - TINTA: ");
        sb.append(Tinta.mostrar(this.tinta));
        sb.append(" - CANTIDAD: ");
        sb.append(this.cantidad);
        return sb.toString();
    }
    
    // METODOS DE CLASE
    public static boolean sonIguales(Pluma p, Tinta t){
        return p.tinta.equals(t);
    }
    
    public static boolean sonDistintos(Pluma p, Tinta t){
        return (!Pluma.sonIguales(p, t));
    }
    
    public static Pluma add(Pluma p, Tinta t) {
        if (Pluma.sonIguales(p, t)) p.cantidad++;
        return p;
    }
    
    public static Pluma remove(Pluma p, Tinta t) {
        if (p.cantidad <= 0) return p;
        if (Pluma.sonIguales(p, t)) p.cantidad--;
            return p;
        }
    
    
}
    
    

