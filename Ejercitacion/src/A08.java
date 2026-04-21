/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * [A.08] Recibos de sueldo
    Por teclado se ingresa el valor hora, el nombre, la antigüedad (en años) y la cantidad de horas
    trabajadas en el mes de N empleados de una fábrica.
    Se pide calcular el importe a cobrar teniendo en cuenta que el total (que resulta de multiplicar el
    valor hora por la cantidad de horas trabajadas), hay que sumarle la cantidad de años trabajados
    multiplicados por $51000, y al total de todas esas operaciones restarle el 13% en concepto de
    descuentos.
    Mostrar el recibo correspondiente con el nombre, la antigüedad, el valor hora, el total a cobrar en
    bruto, el total de descuentos y el valor neto a cobrar de todos los empleados ingresados.
    Nota: Utilizar estructuras repetitivas y selectivas.
 */
import java.util.Scanner;

public class A08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valorHora;
        String nombre;
        int antiguedad;
        int cantidadHoras;
        System.out.println("Ingrese cantidad de empleados:");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
        System.out.println("Ingrese el nombre: ");
        nombre = sc.nextLine();

        System.out.println("Ingrese valor hora: ");
        valorHora = sc.nextInt();

        System.out.println("Ingrese la antiguedad:");
        antiguedad = sc.nextInt();

        System.out.println("Ingrese la cantidad de horas: ");
        cantidadHoras = sc.nextInt();
        
        sc.nextLine();
            
        int totalHoras = valorHora * cantidadHoras;
        int anos = antiguedad * 51000;
        
        int total = totalHoras + anos;
        double descuento = total * 0.13;
        double descuentoAplicado = total - descuento;
        
            System.out.println("Nombre: " + nombre);
            System.out.println("Antiguedad: " + antiguedad);
            System.out.println("Valor hora: " + valorHora);
            System.out.println("Total a cobrar de un bruto: " + total);
            System.out.println("Descuento: " + descuento);
            System.out.println("Descuento aplicado: " + descuentoAplicado);
        }
        
        
    }
}
