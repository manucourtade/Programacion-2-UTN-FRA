/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package claude3;

/**
 *
 * @author court
 */
import claude3.Doctor;

public class Hospital {
    private String nombre;
    Doctor[] doctores = new Doctor[3];
    int cantidadDoctores = 0;  // necesitás un contador
    
    Hospital(String nombre) {
        this.nombre = nombre; 
    }

    public void agregarDoctor(Doctor d) {
        if (cantidadDoctores < doctores.length) {
            doctores[cantidadDoctores] = d;
            cantidadDoctores++;
            System.out.println("Dr. " + d.getNombre() + " agregado al hospital " + nombre);
        } else {
            System.out.println("El hospital " + nombre + " está completo");
        }
    }
    
    public Doctor buscarDoctorDisponible() {
        for (int i = 0; i < doctores.length; i++) {
            if (doctores[i] != null && doctores[i].getPacienteActual() == null) {
                return doctores[i];
            }
        }
        return null; // ninguno disponible
    }
    
    public void mostrarEstado() {
        for (int i = 0; i < doctores.length; i++) {
            if (doctores[i] != null) {
                String estado = doctores[i].getPacienteActual() == null ? "Disponible" : "Ocupado";
                System.out.println("Dr. " + doctores[i].getNombre() + " - " + estado);
            }
        }
    }   
}