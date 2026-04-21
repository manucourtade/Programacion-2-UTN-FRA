/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * [A.06] Bis sextus dies ante calendas martii
    Escribir un programa que determine si un año es bisiesto.
    Un año es bisiesto si es múltiplo de 4. Los años múltiplos de 100 no son bisiestos, salvo si ellos
    también son múltiplos de 400. Por ejemplo: el año 2000 es bisiesto pero 1900 no.
    Pedirle al usuario un año de inicio y otro de fin y mostrar todos los años bisiestos en ese rango.
    Nota: Utilizar estructuras repetitivas, selectivas y la función módulo (%).
 */
import java.util.Scanner;

public class A06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int anoInicio = input.nextInt();
        int anoFin = input.nextInt();
        
        for (int i = anoInicio; i <= anoFin; i++) {
            if ((i % 4 == 0 && i % 100 != 0) || (i % 400 == 0)) {
                System.out.println(i);
            }
            
        }
    }
}



