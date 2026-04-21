/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package d03;
import PR_CATEGORIA.*;
/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
        Categoria c1 = new Categoria("K1", 2000);
        Producto p1 = new Producto("Guante Fairtex", 14233.33);
        
        System.out.println(c1.mostrar());
        System.out.println(p1.mostrar());
        Producto.establecerCategoria(c1, "K1", 2000, 34);
        System.out.println(p1.mostrar());
    }
    
}
