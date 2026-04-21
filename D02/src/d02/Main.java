/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package d02;
import TintaPack.*;
/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
        Tinta t1 = new Tinta();
        Pluma p1 = new Pluma("BIC", t1, 6);
        System.out.println(Tinta.mostrar(t1));
        System.out.println(Pluma.sonIguales(p1, t1));
        System.out.println(p1.mostrar());
        Pluma.add(p1, t1);
        
    }
}
