/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * 
 * [A.12] Cajero automático
    ❖ Pedir PIN (simulado, hasta 3 intentos).
    ❖ Mostrar menú: Consultar saldo, Extraer, Depositar y Salir.
    ❖ Controlar que no se permita extraer más del saldo.
    ❖ Repetir menú hasta que el usuario elija Salir.
    Nota: PIN -> 1234, saldo inicial 912000. Validar la opción del menú elegida. Si se superan los tres
    intentos, mostrar mensaje y salir de la aplicación.
 */
import java.util.Scanner;

public class A12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 1234;
        int intentos = 3;
        int saldo = 912000;
        boolean acceso = false;

        // VALIDAR PIN
        while (intentos > 0) {
            System.out.println("Introduzca el PIN:");
            int intento = sc.nextInt();

            if (intento == pin) {
                acceso = true;
                break;
            } else {
                intentos--;
                System.out.println("PIN incorrecto. Intentos restantes: " + intentos);
            }
        }

        if (!acceso) {
            System.out.println("Tarjeta bloqueada");
            return;
        }

        // MENU
        String menu;

        do {
            System.out.println("\n1. Consultar saldo");
            System.out.println("2. Extraer");
            System.out.println("3. Depositar");
            System.out.println("4. Salir");

            sc.nextLine(); // limpiar buffer
            System.out.println("Ingrese opcion:");
            menu = sc.nextLine();

            if (menu.equals("1")) {
                System.out.println("Saldo: " + saldo);

            } else if (menu.equals("2")) {
                System.out.println("¿Cuanto desea extraer?");
                int extraer = sc.nextInt();

                if (extraer <= saldo) {
                    saldo -= extraer;
                    System.out.println("Nuevo saldo: " + saldo);
                } else {
                    System.out.println("Saldo insuficiente");
                }

            } else if (menu.equals("3")) {
                System.out.println("¿Cuanto desea depositar?");
                int depositar = sc.nextInt();
                saldo += depositar;
                System.out.println("Nuevo saldo: " + saldo);

            } else if (menu.equals("4")) {
                System.out.println("Saliendo...");

            } else {
                System.out.println("Opcion incorrecta");
            }

        } while (!menu.equals("4"));
    }
}
            
        
    
        
