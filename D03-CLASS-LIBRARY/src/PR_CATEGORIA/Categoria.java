/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PR_CATEGORIA;

/**
 *
 * @author court
 */
public class Categoria {
    String nombre;
    int codigo;
    public Categoria(){
        this.nombre = "Sin nombre";
        this.codigo = -1;
    }
    public Categoria(String nombre){
        this.nombre = nombre;
        this.codigo = -1;
    }
    public Categoria(String nombre, int codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }
    
    public static boolean sonIguales(Categoria c1, Categoria c2){
        return c1.equals(c2);
    }
    public static boolean sonDistintos(Categoria c1, Categoria c2){
        return (!c1.equals(c2));
    }
    
    @Override
    public String toString() {
        return " - " + nombre + " - " + codigo;
}
    public String mostrar(){
        StringBuilder sb = new StringBuilder("Nombre: ");
        sb.append(nombre);
        sb.append(" - Codigo: ");
        sb.append(codigo);
        return sb.toString();
    }
    
    public static String mostrar(Producto p){
        return p.mostrar();
    }
    
    
}
