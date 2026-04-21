/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package claude3;

/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
        Hospital h1 = new Hospital("Blas Dubarry");
        
        Doctor d1 = new Doctor("Manuel", "Traumatologia");
        Doctor d2 = new Doctor("Camila", "Cirugia");
        Doctor d3 = new Doctor("Catalina", "Deportologia");
        
        Paciente p1 = new Paciente("Jose", "48432044", false);
        Paciente p2 = new Paciente("Marco", "44452044", false);
        Paciente p3 = new Paciente("Laura", "48462044", false);
        Paciente p4 = new Paciente("Josefina", "78432044", false);
        Paciente p5 = new Paciente("Martina", "47432044", false);
        
        d1.asignarPaciente(p1);
        h1.buscarDoctorDisponible();
        h1.mostrarEstado();
        p1.darDeAlta();
    }
}
