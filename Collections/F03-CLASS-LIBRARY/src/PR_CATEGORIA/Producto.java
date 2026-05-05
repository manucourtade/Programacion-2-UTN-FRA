/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PR_CATEGORIA;
import PR_CATEGORIA.Categoria;
import java.util.Arrays;
/**
 *
 * @author court
 */
public class Producto {
    public String nombre;
    public double precio;
    public Categoria[] categoria = new Categoria[3];
    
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
        return p1 == p2;
    }
    public static boolean sonDistintos(Producto p1, Producto p2){
        return ! Producto.sonIguales(p1, p2);
    }            
    private String mostrar(){
        StringBuilder sb = new StringBuilder("Nombre: ");
        sb.append(nombre);
        sb.append(" - Precio: ");
        sb.append(precio);
        sb.append(" - Categoria: ");
        sb.append(Arrays.toString(categoria));
        return sb.toString();
    }
    
    public static String mostrar(Producto p){
        return p.mostrar();
    }
    
    
    
}
