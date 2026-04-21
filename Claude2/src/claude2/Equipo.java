/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package claude2;

/**
 *
 * @author court
 */
import claude2.Cancha;

public class Equipo {
    String nombreEquipo;
    Cancha canchaAsignada;
    
    Equipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }
    
    public void hacerReserva(Cancha c) {
        if (canchaAsignada != null) {
            System.out.println(nombreEquipo + " ya reservo cancha");
        } else if (c.isReservada()) {
            System.out.println(c.getNombre() + " ya fue reservada por otro equipo");
        } else {
            canchaAsignada = c;
            c.reservar();
            System.out.println(c.getNombre() + " ha sido reservada por " + nombreEquipo);
        }
    }
    
    public void cancelarReserva() {
        if (canchaAsignada != null) {
            canchaAsignada.liberar();
            System.out.println("Termino la reserva de " + nombreEquipo);
            canchaAsignada = null;
        } else System.out.println(nombreEquipo + " no tiene ninguna reserva");
    }
}
