/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package adivinarnumeros;

/**
 *
 * @author court
 */
import java.util.Random;
import java.util.Scanner;

public class Adivinadora {
    Random rm = new Random();

    int numeroSecreto;
    int intentos;

    Adivinadora() {
        this.numeroSecreto = rm.nextInt(1, 301);
    }

    public void dificultad(String nivel) {
        if (nivel.equals("m")) intentos = 50;
        else if (nivel.equals("d")) intentos = 10;
        else if (nivel.equals("f")) intentos = -1; // infinito
        else System.out.println("Ingreso invalido!");
    }

    public String adivinar(int n) {
        if (intentos == 0) return "Has perdido";

        if (n < numeroSecreto) {
            if (intentos > 0) intentos--;
            return "Mayor, te quedan " + intentos + " intentos";
        } 
        else if (n > numeroSecreto) {
            if (intentos > 0) intentos--;
            return "Menor, te quedan " + intentos + " intentos";
        } 
        else {
            return "Igual, has ganado!";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Adivinadora juego = new Adivinadora();

        System.out.println("Ingrese dificultad (f m d): ");
        String nivel = sc.nextLine();
        juego.dificultad(nivel);

        while (true) {
            System.out.println("Ingrese un numero:");
            int n = sc.nextInt();

            String resultado = juego.adivinar(n);
            System.out.println(resultado);

            if (resultado.contains("ganado") || resultado.contains("perdido")) {
                break;
            }
        }
    }
}