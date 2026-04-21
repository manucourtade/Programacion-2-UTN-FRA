/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * [A.09] Dibujando un triángulo rectángulo
    Escribir un programa que muestre por consola una pirámide como la siguiente:
    *
    ***
    *****
    *******
    *********
    El usuario indicará cuál será la altura de la pirámide ingresando un número entero positivo. Para el
    ejemplo anterior la altura ingresada fue de 5.
    Validar que el número ingresado sea mayor a 1.
    * Nota: Utilizar estructuras repetitivas y selectivas.
 */
import java.util.Scanner;
public class A09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Ingrese la altura de la piramide:");
        int altura = sc.nextInt();         
        while (altura <= 0) {
        System.out.println("Ingrese una altura válida:");
        altura = sc.nextInt();
    }
        for (int i = 1; i <= altura; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("*");
            }
            System.out.println();
        }
    }
}
        
        
        
        
