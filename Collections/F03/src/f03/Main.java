/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package f03;
import PR_CATEGORIA.*;
/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
        Categoria c1 = new Categoria("K1", 2000);
        Producto p1 = new Producto("Guante Fairtex", 14233.33);

        System.out.println(Categoria.mostrar(c1));
        System.out.println(Producto.mostrar(p1));

        Categoria.definirArray(p1.categoria, c1, p1);

        System.out.println(Producto.mostrar(p1));
    }
    
}
