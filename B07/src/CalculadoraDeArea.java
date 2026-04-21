/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 */
import java.util.Scanner;

public class CalculadoraDeArea {
    public static double calcularAreaCuadrado (double longitudLado) {
        return longitudLado * 2;
    }
    public static double calcularAreaTriangulo (double base, double altura) {
        return altura * base;
    }
    public static double calcularAreaCirculo (double radio) {
        return Math.PI * Math.pow(radio, 2);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la longitud del lado del cuadrado: ");
        double longitud = sc.nextDouble();
        double areaCuadrado = CalculadoraDeArea.calcularAreaCuadrado(longitud);
        sc.nextLine();
        
        System.out.println("Ingrese la base del triangulo: ");
        double base = sc.nextDouble();
        sc.nextLine();
        System.out.println("Ingrese la altura del triangulo: ");
        double altura = sc.nextDouble();
        double areaTriangulo = CalculadoraDeArea.calcularAreaTriangulo(base, altura);
        sc.nextLine();
        
        System.out.println("Ingrese el radio del circulo: ");
        double radio = sc.nextDouble();
        double areaCirculo = CalculadoraDeArea.calcularAreaCirculo(radio);
        
        sc.close();
        
        System.out.println("Area del cuadrado: " + areaCuadrado);
        System.out.println("Area del triangulo: " + areaTriangulo);
        System.out.println("Area del circulo: " + areaCirculo);
    }
}
