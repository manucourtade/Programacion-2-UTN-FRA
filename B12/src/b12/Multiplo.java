/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package b12;

/**
 *
 * @author court
 
 */
import java.util.Scanner;

public class Multiplo {

    public static boolean esMultiploDe(int a, int b) {
        return b % a == 0;
    }

    public static int contarMultiplos(int desde, int hasta, int base) {
        int contador = 0;

        for (int i = desde; i <= hasta; i++) {
            if (i % base == 0) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el primer numero:");
        int a = sc.nextInt();

        System.out.println("Ingrese el segundo numero:");
        int b = sc.nextInt();

        if (esMultiploDe(a, b)) {
            System.out.println(b + " es multiplo de " + a);
        } else {
            System.out.println(b + " NO es multiplo de " + a);
        }

        System.out.println("Ingrese desde:");
        int desde = sc.nextInt();

        System.out.println("Ingrese hasta:");
        int hasta = sc.nextInt();

        System.out.println("Ingrese base:");
        int base = sc.nextInt();

        int resultado = contarMultiplos(desde, hasta, base);
        System.out.println("Cantidad de multiplos: " + resultado);
    }
}