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
import claude.Veterinario;

public class Main {
    public static void main(String[] args) {
        Veterinario v1 = new Veterinario("Jorge");
        Veterinario v2 = new Veterinario("Manuel");
        
        Mascota m1 = new Mascota("Juancri", "Golden Retriever", false);
        Mascota m2 = new Mascota("Polaco", "Golden Retriever", false);
        Mascota m3 = new Mascota("Muni", "Gato", false);
        
        v1.atender(m1);
        v2.atender(m1);
        
        m1.mostrarInformacion();
        
        
    }
}
