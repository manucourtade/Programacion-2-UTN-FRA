/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package b13;

/**
 *
 * @author court
 */
import java.util.Random;
import java.util.Scanner;

public class DadoVirtual {
    
    public static int tirar() {
        Random numAleatorio = new Random();
        return numAleatorio.nextInt(6) + 1;
    }
    
    public static String tirarVariasVeces(int veces) {
        String res = "";
    
        for (int i = 0; i < veces; i++) {
            int tirada = tirar(); // guardo la tirada
            System.out.println(tirada);
            res += tirada + " "; // agrego espacio para que se lea mejor
        }
        
        return res; // ✅ ahora está fuera del for
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese la cantidad de lanzamientos:");
        int veces = sc.nextInt();
        
        String res = tirarVariasVeces(veces);
        System.out.println("Resultado final: " + res);
    }
}