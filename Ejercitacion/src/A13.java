/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * [A.13] ¡Adivinate el numerín, crack!
    Generar una aplicación que permita al usuario ingresar su nombre y elegir la dificultad (Fácil: 10
    intentos, Medio: 5 intentos y Difícil: 3 intentos) para adivinar un número aleatorio (*).
    Validar que el nombre no esté vacío y que la opción de dificultad sea F, M o D.
    Por cada intento, el usuario ingresará un número y se le indicará si el número es mayor, menor o es
    el número secreto. Si el usuario no adivina el número en la cantidad de intentos seleccionados, se
    deberá informar por consola de lo acontecido.
 */
import java.util.Scanner;

public class A13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese su nombre:");
        String nombre = sc.nextLine();

        if (nombre.isEmpty()) {
            System.out.println("No ingrese nombre vacio.");
            return;
        }

        // DIFICULTAD
        System.out.println("Elegir la dificultad");
        System.out.println("F. Facil (10 intentos)");
        System.out.println("M. Medio (5 intentos)");
        System.out.println("D. Dificil (3 intentos)");

        String menu = sc.nextLine();
        int intentos;

        if (menu.equalsIgnoreCase("F")) {
            intentos = 10;
        } else if (menu.equalsIgnoreCase("M")) {
            intentos = 5;
        } else if (menu.equalsIgnoreCase("D")) {
            intentos = 3;
        } else {
            System.out.println("Opcion incorrecta.");
            return;
        }

        int rango = nombre.length() * 13 +7;
        int intento = 0;

        // JUEGO
        while (intentos > 0 && intento != rango) {
            System.out.println("Ingrese un numero:");
            intento = sc.nextInt();

            if (intento < rango) {
                intentos--;
                System.out.println("MAS GRANDE... Intentos: " + intentos);

            } else if (intento > rango) {
                intentos--;
                System.out.println("MAS PEQUEÑO... Intentos: " + intentos);

            } else {
                System.out.println("🎉 ACERTASTE " + nombre + "!");
            }
        }

        if (intento != rango) {
            System.out.println("Perdiste. El numero era: " + rango);
        }
    }
}
