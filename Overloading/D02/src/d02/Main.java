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
        Tinta t2 = new Tinta();
        t2.setColorTipo(Color.BLANCO, Tipo.COMUN);
        
        Pluma p1 = new Pluma();
        
   
        
        System.out.println(p1.mostrar());
        Pluma.add(p1, t1);
        System.out.println(p1.mostrar());
        Pluma.remove(p1, t1);
        Pluma.remove(p1, t1);
        System.out.println(p1.mostrar());
        System.out.println(Pluma.sonIguales(p1, t1));
        System.out.println(Tinta.sonDistintos(t1, t2));
        
    }
    
}
