/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * 
 * [A.01] Máximos, mínimos y promedios
    Ingresar 5 números por consola, guardandolos en una variable escalar.
    Calcular y mostrar: el valor máximo, el valor mínimo y el promedio.
    Nota: utilizar estructuras repetitivas.
 */
import java.util.Scanner;

public class A01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
        int num;
        int max = 0;
        int min = 0;
        int suma = 0;
    
        for (int i = 0; i < 5; i++) {
    
            System.out.println("Ingrese el numero " + (i + 1) + ": ");
            num = input.nextInt();
            suma += num;
    
            if (i == 0) {
                min = num;
                max = num;
            }
            if (max < num) {
                max = num;
            }
            if (min > num) {
                min = num;
            }
    
        }
        double promedio = suma / 5.0;
        System.out.println("NUM MAXIMO: " + max);
        System.out.println("NUM MINIMO: " + min);
        System.out.println("PROMEDIO GENERAL: " + promedio);
    }

}
