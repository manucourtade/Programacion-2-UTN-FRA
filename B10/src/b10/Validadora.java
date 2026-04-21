/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package b10;

/**
 *
 * @author court
 */
import java.util.Scanner;

public class Validadora {
    public static boolean esClaveFuerte (String clave) {
        int contador = 0;
        boolean tieneMinus = false;
        boolean tieneMayus = false;
        
        if (clave.length() < 8) 
            return false;
        
        for (int i = 0; i < clave.length(); i++) {
            char c = clave.charAt(i);
            if (Character.isUpperCase(c)) {
                tieneMayus = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinus = true;
            }
            if (Character.isDigit(c)) {
                contador++;
            }
        }
        return tieneMinus && tieneMayus && contador <= 2;
    }
    
    //B11 CAPICUA 
    public static boolean esCapicua(int n) {
    int original = n;
    int invertido = 0;

    while (n > 0) {
        int digito = n % 10;        // saco último dígito
        invertido = invertido * 10 + digito; // lo agrego al revés
        n = n / 10;               // elimino el último dígito
    }

    return original == invertido;
}
        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese num para saber si es capicua:");
        int n = sc.nextInt();
        
        //B11
        if (esCapicua(n)) {
            System.out.println("Es capicua!");
        } else System.out.println("No es capicua!");
        
        String clave = "";
        do {
            System.out.println("Ingrese una clave: ");
            clave = sc.nextLine();
            
            if (Validadora.esClaveFuerte(clave)) {
                System.out.println("Esta clave cumple las condiciones es fuerte!");
            } else {
                System.out.println("Esta clave es debil!");
            }
        } while (!esClaveFuerte(clave));
    }
        
}
    

