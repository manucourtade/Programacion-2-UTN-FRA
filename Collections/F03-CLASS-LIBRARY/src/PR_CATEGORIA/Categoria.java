/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PR_CATEGORIA;
import java.util.Arrays;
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
        return c1 == c2;
    }
    public static boolean sonDistintos(Categoria c1, Categoria c2){
        return ! Categoria.sonIguales(c1, c2);
    }
    
    public static Categoria[] definirArray(Categoria[] arrayCategoria ,Categoria c, Producto p) {
        for (int i = 0; i < arrayCategoria.length; i++) {
            if (arrayCategoria[i] == null) {
                arrayCategoria[i] = c;
                return arrayCategoria;
            }
        }
        if (p.categoria != null) {
            for (int j = 0; j < p.categoria.length; j++) {
                if (p.categoria[j] == c) {
                    p.precio = (double)c.codigo;
                    return arrayCategoria;
                }
            }
        }
        return arrayCategoria;
    }
            
        

    public static String mostrar(Categoria[] array) {
    StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
        if (array[i] != null) {
            sb.append(array[i].mostrar());
            sb.append("\n");
        }
    }
    return sb.toString();
    }
    private String mostrar(){
        StringBuilder sb = new StringBuilder("Nombre: ");
        sb.append(nombre);
        sb.append(" - Codigo: ");
        sb.append(codigo);
        return sb.toString();
    }
    
    public static String mostrar(Categoria c){
        return c.mostrar();
    }
    
    
}
