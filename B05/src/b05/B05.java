/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package b05;

/**
 *
 * @author court
 */
import java.util.Scanner;

public class B05 {
    static String tabla (int num) {
        StringBuilder sb = new StringBuilder();
        int res;
        System.out.println("Tabla de multiplicar de " + num + ":");
        for (int i = 1; i <= 10; i++) {
            res = num * i;
            sb.append(num);
            sb.append(" x ");
            sb.append(i);
            sb.append(" = " );
            sb.append(res);
            sb.append("\n");
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        
        String resultado = B05.tabla(num);
        System.out.println(resultado);
        
    }
}

