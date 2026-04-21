/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package claude2;

/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
        Cancha c1 = new Cancha("Paso a Paso", "22 bis y 121", false);
        Cancha c2 = new Cancha("Trocha", "15 e40/24", false);
    
        Equipo e1 = new Equipo("Club Mercedes");
        Equipo e2 = new Equipo("Club Estudiantes");
        
        e1.hacerReserva(c1);
        e2.hacerReserva(c1);
        
        c1.mostrarInformacion();
        e1.cancelarReserva();
        c1.mostrarInformacion();
        
    
    }
}
