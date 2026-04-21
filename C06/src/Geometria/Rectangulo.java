/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Geometria;

/**
 *
 * @author court
 */
import Geometria.Punto;

public class Rectangulo {
    Punto vertice1;
    Punto vertice2;
    Punto vertice3;
    Punto vertice4;

    Rectangulo(Punto vertice1, Punto vertice3) {
        this.vertice1 = vertice1;
        this.vertice3 = vertice3;

        // Calcular los otros dos vértices
        this.vertice2 = new Punto(vertice3.getX(), vertice1.getY());
        this.vertice4 = new Punto(vertice1.getX(), vertice3.getY());
    }

    public Punto getVertice1() {
        return vertice1;
    }

    public Punto getVertice2() {
        return vertice2;
    }

    public Punto getVertice3() {
        return vertice3;
    }

    public Punto getVertice4() {
        return vertice4;
    }

    private double getArea() {
        double base = Math.abs(vertice1.getX() - vertice3.getX());
        double altura = Math.abs(vertice1.getY() - vertice3.getY());
        return base * altura;
    }

    private double getPerimetro() {
        double base = Math.abs(vertice1.getX() - vertice3.getX());
        double altura = Math.abs(vertice1.getY() - vertice3.getY());
        return 2.0 / (base + altura);
    }
    
    public static void mostrar() {
        //Rectangulo r1 = new Rectangulo();
    } 
    public static void main(String[] args) {
    }
}
