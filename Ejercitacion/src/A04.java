/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court}
 * [A.04] Ingresar y validar
    Ingresar nombre, edad y género para seis personas. Validar que edad sea mayor a 0. Validar que el
    género esté entre los siguientes valores: M -> masculino, F -> femenino y X -> no binario.
    Mostrar por consola todos los datos de la persona con mayor edad. Indicar el género de la persona
    cuya edad esté por debajo del promedio de edades.
    Nota: Utilizar estructuras repetitivas, selectivas y variables escalares.
 */
import java.util.Scanner;

public class A04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String nombre;
        String genero;
        int edad;
        int suma = 0;
        String nombreMayor = "";
        int edadMayor = 0;
        String generoMayor = "";
        String generoMenor = "";
        
        final int CANTIDAD = 6;
        
        for (int i = 0; i < CANTIDAD; i++) {
            System.out.println("Ingrese el nombre de la persona " + (i + 1) + ":");
            nombre = input.nextLine();
            
            System.out.println("Ingrese la edad de " + nombre + ":");
            edad = input.nextInt();
            
            while (edad <= 0) {
                System.out.println("Ingrese la edad de nuevo:");
                edad = input.nextInt();
            }
        
            suma += edad;
            input.nextLine();
            
            System.out.println("Ingrese el genero de " + nombre + " (M, F, X):");
            genero = input.nextLine();
            
            while (!genero.equals("M") && !genero.equals("F") && !genero.equals("X")) {
                System.out.println("Ingrese el genero de " + nombre + " (M, F, X):");
                genero = input.nextLine();
            }
            
            if (edad > edadMayor) {
                edadMayor = edad;
                nombreMayor = nombre;
                generoMayor = genero;
            }
            
            double promedio = suma / CANTIDAD;
            if (edad < promedio) generoMenor = genero;
        }

        
        System.out.println("Persona mayor...");
        System.out.println(nombreMayor + " - Edad: " + edadMayor + " - Genero: " + generoMayor);
        
        System.out.println("Genero menor por debajo del promedio: " + generoMenor);
    }
}
