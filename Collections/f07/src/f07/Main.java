/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package f07;
import pintar.*;
/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
        Tempera t1 = new Tempera(Color.ROJO, "Impacto", 4);
        Paleta p1 = new Paleta(10);
        Tempera.mostrar(t1);
        Tempera.add(t1, 3);

        Paleta.add(p1, t1);
        System.out.println(Paleta.sonIguales(p1, t1));
        System.out.println(p1.mostrar());
    }
}
        
        
    
