/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package claude2;

/**
 *
 * @author court
 */
public class Cancha {
    private String nombre;
    private String ubicacion;
    private boolean reservada;
    
    Cancha(String nombre, String ubicacion, boolean reservada) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.reservada = reservada;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public boolean isReservada() {
        return reservada;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void setReservada(boolean reservada) {
        this.reservada = reservada;
    }
    
    public boolean reservar() {
        if (!reservada) reservada = true;
        return reservada;
    }
    
    public boolean liberar() {
        if (reservada) reservada = false;
        return reservada;
    }
    
    public void mostrarInformacion() {
        System.out.println("--------------------------------------------------");
        System.out.println("Cancha: " + nombre);
        System.out.println("Ubicacion: " + ubicacion);
        if (reservada) System.out.println("Reservada: Si");
        else System.out.println("Reservada: No");
        System.out.println("--------------------------------------------------");
    }
    
    
}

