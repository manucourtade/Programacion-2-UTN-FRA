/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PR_CATEGORIA;
import PR_CATEGORIA.Categoria;
/**
 *
 * @author court
 */
public class Producto {
    String nombre;
    double precio;
    Categoria categoria;
    
    public Producto() {
        this.nombre = "Sin nombre";
        this.precio = -1;
    }
    public Producto(String nombre) {
        this.nombre = nombre;
        this.precio = -1;
    }
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    public static boolean sonIguales(Producto p1, Producto p2){
        return p1.equals(p2);
    }
    public static boolean sonDistintos(Producto p1, Producto p2){
        return (!p1.equals(p2));
    }
    
    public static Categoria establecerCategoria(Categoria c, String nombre, int cod, double precio){
        Categoria c1 = new Categoria(nombre, cod);
        if (c == null) {
            return c1;
        } else if (c.nombre.equals(nombre) && c.codigo == cod) {
            precio = (double)cod;
            return c;
        }
        return c;
    }
    
    public String mostrar(){
        StringBuilder sb = new StringBuilder("Nombre: ");
        sb.append(nombre);
        sb.append(" - Precio: ");
        sb.append(precio);
        sb.append(" - Categoria: ");
        sb.append(categoria);
        return sb.toString();
    }
    
    public static String mostrar(Producto p){
        return p.mostrar();
    }
}
