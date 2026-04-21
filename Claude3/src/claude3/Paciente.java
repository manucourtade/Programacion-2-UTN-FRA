/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package claude3;

/**
 *
 * @author court
 */
public class Paciente {
    private String nombre;
    private String dni;
    private boolean internado;
    
    Paciente(String nombre, String dni, boolean internado) {
        this.nombre = nombre;
        this.dni = dni;
        this.internado = internado;
    }
    
    public String getNombre() {
        return nombre;
    }
    public String getDni() {
        return dni;
    }
    public boolean isInternado(){
        return internado;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setDni(String dni){
        this.dni = dni;
    }
    public void setInternado(boolean internado){
        this.internado = internado;
    }
    
    public boolean internar() {
        if (!internado) internado = true;
        return internado;
    }
    
    public boolean darDeAlta(){
        if (internado) internado = false;
        return internado;
    }
    
    public void mostrarInformacion() {
        System.out.println("------------------------------");
        System.out.println("Paciente: " + nombre);
        System.out.println("DNI: " + dni);
        if (internado) System.out.println("Internado: Si");
        else System.out.println("Internado: No");
    }
    
}
