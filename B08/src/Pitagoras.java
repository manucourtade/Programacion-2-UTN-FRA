/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 */
import java.util.Scanner;

public class Pitagoras {
    public static boolean cm (double base, double altura) {
        return base > 0 && altura > 0;
    }
    
    public static double teoremaPitagoras (double b, double a) {
        double b2 = Math.pow(b, 2);
        double a2 = Math.pow(a, 2);
        double suma = b2 + a2;
        return Math.sqrt(suma);
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double res = 0;
        double a = 0;
        double b = 0;
        while (!Pitagoras.cm(b, a)) {
            System.out.println("Ingrese la base en cm:");
            b = sc.nextDouble();

            System.out.println("Ingrese la altura en cm:");
            a = sc.nextDouble();
                
        
        }
        
     res = Pitagoras.teoremaPitagoras(b, a);
        System.out.println("Longitud de la hiotenusa: " + res);
    }
}
