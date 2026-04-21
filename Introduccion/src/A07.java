/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * [A.07] ¿Cuántos días viviste?
    Hacer un programa que pida por pantalla la fecha de nacimiento de una persona (día, mes y año) y
    calcule el número de días vividos por esa persona hasta la fecha actual (tomar la fecha del sistema
    con LocalDateTime.now()).
    Nota: Utilizar estructuras selectivas. Tener en cuenta los años bisiestos.
 */
import java.time.LocalDateTime;
import java.util.Scanner;

public class A07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //int dia;
        //int mes;
        //int ano;
        
        System.out.println("Ingrese tu dia de nacimeiento:");
        //dia = sc.nextInt();
        
        sc.nextLine();
        
        System.out.println("Ingrese el mes de nacimiento:");
        //mes = sc.nextInt();
        
        sc.nextLine();
        
        System.out.println("Ingrese el año de nacimiento:");
        //ano = sc.nextInt();
        

        LocalDateTime.now();
    }
}
