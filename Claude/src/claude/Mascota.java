/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package claude;

/**
 *
 * @author court
 */
public class Mascota {
    String nombre;
    String especie;
    boolean enConsulta;
    
    Mascota (String nombre, String especie, boolean enConsulta) {
        this.nombre = nombre;
        this.especie = especie;
        this.enConsulta = enConsulta;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getEspecie() {
        return especie;
    }
    
    public boolean getEnConsulta(){
        return enConsulta;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setEnConsulta(boolean enConsulta) {
        this.enConsulta = enConsulta;
    }
    
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        if (enConsulta) System.out.println("En consulta: Si");
        else System.out.println("En consulta: No");
    }
    
    public boolean iniciarConsulta() {
        if (!enConsulta) enConsulta = true;
        else System.out.println("Este animal ya esta siendo atendido");
        return enConsulta;
    }
    
    public boolean finalizarConsulta() {
        if (enConsulta) enConsulta = false;
        return enConsulta;
    }
    
    
}

