/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package f02;
import java.util.Arrays;
import java.util.Scanner;
/**
 *
 * @author court
 */
public class ClasificarOrdenar {
    static double menor = -1;
    static double mayor = -1;
    
    static double validacion(double nota) {
        if (nota < 0 || nota > 10) return -1;
        return nota;
    }
    
    static void menorMayor(double nota, int i) {
        if (i == 0){
            menor = nota;
            mayor = nota;
        }
        if (nota > mayor) mayor = nota;
        if (nota < menor) menor = nota;
    }
    
    static double promedioNotas(double suma, double[] notas) {
        return suma / notas.length;
    
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] notas = new double[4];
        double nota;
        double suma = 0;
  
            for (int i = 0; i < notas.length; i++) {
                System.out.println("Ingrese la nota:");
                nota = sc.nextDouble();
                
                while(ClasificarOrdenar.validacion(nota) == -1) {
                    System.out.println("Ingrese notas entre 0-10:");
                    nota = sc.nextDouble();
                }
                notas[i] = nota;
                
                ClasificarOrdenar.menorMayor(notas[i], i);
                suma += notas[i];
            }
            double promedio = ClasificarOrdenar.promedioNotas(suma, notas);
           
              
        System.out.println("Lista de notas: " + Arrays.toString(notas));
        System.out.println("Numero mayor: " + mayor);
        System.out.println("Numero menor: " + menor);
        System.out.println("Promedio de las notas: " + promedio);
    }
    
}
