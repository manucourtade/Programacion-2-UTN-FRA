/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * [A.05] Operaciones con datos de entrada
    Solicitar el ingreso de un entero, un decimal y un carácter. Mostrar por consola:
    ❖ La suma del entero y el decimal.
    ❖ El carácter convertido a su valor numérico.
    ❖ El promedio de los tres valores (todos de tipo numérico).
 */
import java.util.Scanner;
public class A05 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int num;
            double decimal;
            String caracter;
            
            System.out.println("INGRESE UN ENTERO:");
            num = input.nextInt();
            
            input.nextLine();
            
            System.out.println("INGRESE UN DECIMAL:");
            decimal = input.nextDouble();
            
            input.nextLine();
            
            System.out.println("INGRESE UN CARACTER: ");
            caracter = input.nextLine();
            
            char c = caracter.charAt(0);
            
            double suma = num + decimal;
            double promedio = (num + decimal + c) / 3.0;
            System.out.println("SUMA ENTERO Y DECIMAL: " + suma);
            System.out.println(caracter + " CONVERTIDO A VALOR NUMERICO: " + (int)c);
            System.out.println("PROMEDIO DE LOS TRES VALORES: " + promedio);
    }
}
