/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package b02;

/**
 *
 * @author court
 */


import b02.ValidarRespuesta;

import java.util.Scanner;

public class ValidarRespuesta {

    public static boolean validarS_N() {
        Scanner sc = new Scanner(System.in);
        String opcion;

        while (true) {
            System.out.println("¿Continua? (S/N)");
            opcion = sc.nextLine();

            if (opcion.equals("S")) {
                return true;
            } else if (opcion.equals("N")) {
                return false;
            } else {
                System.out.println("Error, ingrese solo S o N");
            }
        }
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int acumulador = 0;
        int numero;

        do {
            System.out.println("Ingrese un numero:");
            numero = sc.nextInt();
            acumulador += numero;
            sc.nextLine();

        } while (ValidarRespuesta.validarS_N());

        System.out.println("Suma total: " + acumulador);
    }
}
    
