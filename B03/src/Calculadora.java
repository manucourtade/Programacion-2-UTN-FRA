/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 */

import java.util.Scanner;

public class Calculadora {
    public static  double calcular (int num1, int num2, String operacion) {
        double res;
        if (operacion.equals("+")) {
            res = num1 + num2;
        } else if (operacion.equals("-")) {
            res = num1 - num2;
        } else if(operacion.equals("*")) {
            res = num1 * num2;
        } else if (operacion.equals("/")) {
            res = num1 / (double)num2;
        } else {
            System.out.println("Ingrese una operacion incorrecta vuelva a intentarlo...");
            res = 0;
        }   
        return res;
    }
    
    private static boolean validar (int num2) {
        return num2 != 0;
    }
}

class Main {
    public static void main(String[] args) {
        int num1;
        int num2;
        String op;
        String seguir = "";
        double res;
        
        Scanner sc = new Scanner(System.in);
        
        while (!seguir.equals("s")) {
        System.out.println("Ingrese el primer numero: ");
        num1 = sc.nextInt();
        
        sc.nextLine();
        
        System.out.println("Ingrese el segundo numero:");
        num2 = sc.nextInt();
        
        sc.nextLine();
        System.out.println("Ingrese la operacion (+ - * /):");
        op = sc.nextLine();
        
        if (op.equals("/")) {
               while (num2 == 0) {
                   System.out.println("No se puede dividir por 0, ingrese otro numero:");
                   num2 = sc.nextInt();
               }
           }
        
        res = Calculadora.calcular(num1, num2, op);
        System.out.println("Resultado: " + res);
        
        System.out.println("Desea finalizar?: ");
        seguir = sc.nextLine();
        
            if (seguir.equals("s")) {
                break;
            }
        }
        
    }
}

