/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * 
 * [A.02] Potencias
    Ingresar un número y mostrar: el cuadrado y el cubo del mismo.
    Se debe validar que el número sea mayor que cero, caso contrario, mostrar el mensaje:
    "ERROR.
    ¡Reingresar número!".
    Nota: Utilizar el método ‘pow’ de la clase Math para realizar la operación.
* 
 */
import java.util.Scanner;

public class A02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num;

        do {
            System.out.println("INGRESE EL NUMERO:");
            num = input.nextInt();

            if (num <= 0) {
                System.out.println("ERROR. ¡Reingresar numero!");
            }

        } while (num <= 0);

        double cuadrado = Math.pow(num, 2);
        double cubo = Math.pow(num, 3);

        System.out.println(num + " al cuadrado: " + cuadrado);
        System.out.println(num + " al cubo: " + cubo);
    }
}
