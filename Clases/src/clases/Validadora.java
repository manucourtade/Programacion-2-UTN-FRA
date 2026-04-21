/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

/**
 *
 * @author court
 */
import java.util.Scanner;

public class Validadora {
    static boolean validar(int valor, int min, int max) {
        return valor >= min && valor <= max;
            
        }
    
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0;
        int suma = 0;
        int num;
        int min = 0;
        int max = 0;
        boolean primerNumero = true;

        while (contador < 10) {
            System.out.print("Ingrese un numero: ");
            num = sc.nextInt();

            if (Validadora.validar(num, -100, 100)) {

                if (primerNumero) {
                    min = num;
                    max = num;
                    primerNumero = false;
                } else {
                    if (num > max) max = num;
                    if (num < min) min = num;
                }

                suma += num;
                contador++;
            } else {
                System.out.println("Numero fuera de rango (-100 a 100)");
            }
        }

        double promedio = (double) suma / 10;

        System.out.println("Maximo: " + max);
        System.out.println("Minimo: " + min);
        System.out.println("Promedio: " + promedio);
    }
}
            
            
