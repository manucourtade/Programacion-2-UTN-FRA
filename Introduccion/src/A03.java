/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * 
 * [A.03] Números primos
    Mostrar por pantalla todos los números primos que haya hasta el número que ingrese el usuario por
    2 consola.
    Nota: Utilizar estructuras repetitivas, selectivas y la función módulo (%).
 */
import java.util.Scanner;

public class A03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int freno;
        
        System.out.println("Ingrese limite:");
        freno = input.nextInt();
        
        for (int i = 2; i < freno; i++) {
            boolean esPrimo = true;
            
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo) {
                System.out.println(i);
            }
        }
        
        
    }
}
