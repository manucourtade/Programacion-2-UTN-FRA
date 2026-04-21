/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package c04;

/**
 *
 * @author court
 */
import java.util.Random;

public class Estudiante {
    String apellido;
    String legajo;
    String nombre;
    int notaPrimerParcial;
    int notaSegundoParcial;
    static Random random;

    static {
        random = new Random();
    }
    
    Estudiante (String nombre, String apellido, String legajo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.legajo = legajo;
    }
    
    public void setNotaPrimerParcial (int nota) {
        this.notaPrimerParcial = nota;
    }
    
    public void setNotaSegundoParcial (int nota) {
        this.notaSegundoParcial = nota;
    }
    
    private double calcularPromedio () {
        return (notaPrimerParcial + notaSegundoParcial) / 2.0;
    }
    
    public int calcularNotaFinal () {
        if (notaSegundoParcial >= 4 && notaPrimerParcial >= 4) {
            return random.nextInt(6, 11);
        } return -1;
    }
    
    public void mostrar () {
        
        int notaFinal = calcularNotaFinal();
        System.out.println("Nombre: " + nombre + " - Apellido: " + apellido + " - Legajo: " + legajo);
        System.out.println("Nota 1: " + notaPrimerParcial + " - Nota 2: " + notaSegundoParcial);
        System.out.println(calcularPromedio());
        if (calcularNotaFinal() == -1) {
            System.out.println("Alumno desaprobado");
        } else System.out.println("Nota final: " + notaFinal);
        System.out.println("-------------------------------");
    }
    
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("Manuel", "Courtade", "119960");
        Estudiante e2 = new Estudiante("Catalina", "Games", "235405");
        Estudiante e3 = new Estudiante("Franco", "Regueiro", "953210");
        
        e1.setNotaPrimerParcial(5);
        e1.setNotaSegundoParcial(5); 
        
        e2.setNotaPrimerParcial(8);
        e2.setNotaSegundoParcial(7); 
        
        e3.setNotaPrimerParcial(3);
        e3.setNotaSegundoParcial(4); 
        
        e1.mostrar();
        e2.mostrar();
        e3.mostrar();
    }
    
}
