/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package c03;

/**
 *
 * @author court
 */
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Persona {
    private String nombre;
    private LocalDate fechaDeNacimiento;
    private int dni;
    
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    Persona(String nombre, String fechaDeNacimiento, int dni) {
        this.nombre = nombre;
        this.fechaDeNacimiento = LocalDate.parse(fechaDeNacimiento, formato);
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public int getDni() {
        return dni;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }
    
    private int calcularEdad() {
        LocalDate hoy = LocalDate.now();
        return Period.between(fechaDeNacimiento, hoy).getYears();
    }
    
    public void mostrar() {
        int edad = calcularEdad();

        if (esMayorDeEdad()) {
            System.out.println(nombre + " - Edad: " + edad + " - DNI: " + dni + " - ES MAYOR");
        } else {
            System.out.println(nombre + " - Edad: " + edad + " - DNI: " + dni + " - ES MENOR");
        }
    }
    
        public boolean esMayorDeEdad() {
          return calcularEdad() >= 18;  
        }
    
    public static void main(String[] args) {
        Persona p1 = new Persona("Manuel Courtade", "23/10/2006", 47633587);
        Persona p2 = new Persona("Catalina Games", "29/05/2006", 47276660);
        Persona p3 = new Persona("Betina Vazquez", "13/07/1967", 18506499);
        Persona p4 = new Persona("Marco Courtade", "25/05/2012", 53023123);
        
        p1.mostrar();
        p2.mostrar();
        p3.mostrar();
        p4.mostrar();
        
    }
    
}
