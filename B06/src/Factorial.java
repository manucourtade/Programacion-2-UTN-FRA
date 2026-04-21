/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 */
import java.util.Scanner;

public class Factorial {
    public static int calcularFactorial(int num) {
        int res = 1;

        for (int i = 1; i <= num; i++) {
            res = res * i;
        }

        return res;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese un numero para calcular su factorial:");
        
        int num = sc.nextInt();
        int fac = Factorial.calcularFactorial(num);
        System.out.println("Factorial de " + num + "!" + " = " + fac);
    }
}
