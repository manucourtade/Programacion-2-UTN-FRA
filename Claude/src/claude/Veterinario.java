/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package claude;

/**
 *
 * @author court
 */
import claude.Mascota;

public class Veterinario {
    String nombre;
    Mascota mascotaAtendiendo;
    
    Veterinario(String nombre) {
        this.nombre = nombre;
    }
    
    public void atender(Mascota m) {
        if (mascotaAtendiendo != null) {
            System.out.println("El veterinario " + nombre + " no está disponible");
        } else if (m.getEnConsulta()) {
            System.out.println(m.getNombre() + " ya está en consulta con otro veterinario");
        } else {
            mascotaAtendiendo = m;
            m.iniciarConsulta();
            System.out.println(nombre + " está atendiendo a " + m.getNombre());
        }
    }
    
    public void terminarAtencion() {
        if (mascotaAtendiendo != null) {
            mascotaAtendiendo.finalizarConsulta();
            System.out.println(nombre + " terminó la consulta con " + mascotaAtendiendo.getNombre());
            mascotaAtendiendo = null;
        } else {
            System.out.println(nombre + " no tiene ninguna mascota en consulta");
        }
    }
  
    
}
