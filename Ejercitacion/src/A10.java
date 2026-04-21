/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
* [A.10] Dibujando un triángulo equilátero
    Partiendo de la base del ejercicio anterior, se pide realizar un programa que muestre por consola
    una pirámide como la siguiente:
    *
    ***
    *****
    *******
    *********
    Nota: Utilizar estructuras repetitivas y selectivas.
 */
import java.util.Scanner;

public class A10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int altura = sc.nextInt();
        
        for (int i = 1; i <= altura; i++) {

    // espacios
    for (int j = 1; j <= altura - i; j++) {
        System.out.print(" ");
    }

    // estrellas
    for (int j = 1; j <= (2 * i - 1); j++) {
        System.out.print("*");
    }

    System.out.println();
}
    }
}
