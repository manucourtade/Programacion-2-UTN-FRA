/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package d02;
import D02Package.*;
/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
        Tinta t1 = new Tinta();
        t1.setColorTipo(Color.AZUL, Tipo.CON_BRILLITO); 
        
        Pluma p1 = new Pluma();
        p1.setMarcaTintaCantidad("BIC", t1, 6);
   
        
        System.out.println(p1.mostrar());
        Pluma.add(p1, t1);
        System.out.println(p1.mostrar());
        Pluma.remove(p1, t1);
        Pluma.remove(p1, t1);
        System.out.println(p1.mostrar());
        
    }
    
}
