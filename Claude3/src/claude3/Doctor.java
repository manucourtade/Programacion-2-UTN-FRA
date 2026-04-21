/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package claude3;

/**
 *
 * @author court
 */
import claude3.Paciente;

public class Doctor {
    private String nombre;
    private String especialidad;
    private Paciente pacienteActual;
    
    Doctor(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }
    
    public void asignarPaciente(Paciente p) {
        if (pacienteActual != null) {
            System.out.println("El Dr. " + nombre + " ya tiene un paciente asignado");
        } else if (p.isInternado()) {
            System.out.println(p.getNombre() + " ya está internado");
        } else {
            pacienteActual = p;
            p.internar();
            System.out.println(p.getNombre() + " fue internado por el Dr. " + nombre);
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public Paciente getPacienteActual() {
        return pacienteActual;
    }
    
    public void darDeAlta() {
        if (pacienteActual != null) {
            pacienteActual.darDeAlta();
            pacienteActual = null;
        } else System.out.println("No ha sido internado");
    }
    
    
}
