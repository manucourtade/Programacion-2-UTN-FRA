/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 * [A.11] Calcular la tarifa
    Ingresar el consumo (en KWh), validando que el mismo sea mayor a cero y calcular el monto a pagar
    según lo siguiente:
    ❖ Tarifa básica, si el consumo es menor a 100 KWh.
    ❖ Tarifa media, si el consumo está entre 100 y 500.
    ❖ Tarifa alta, si el consumo es mayor a 500 KWh. A esta tarifa hay que incluir el IVA (21%) en el
    cálculo final.
    Nota: El valor del KWh es de $1.83 (tarifa básica), $2.01 (tarifa media) y de $2.36 (tarifa alta, sin IVA).
 */
import java.util.Scanner;

public class A11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String nivel;
        double tarifa;
        int consumo;        
        do {
            System.out.println("Ingresar el consumo (en KWh):");
            consumo = sc.nextInt();
        } while (consumo < 0);
        
        if (consumo > 500) {
            tarifa = 2.36;
            nivel = "alta";
        } else if (consumo > 100) {
            tarifa = 2.01;
            nivel = "medio";
        } else {
            tarifa = 1.83;
            nivel = "baja";
        }
        
        double total = tarifa * consumo;
        
        if (nivel.equals("alta")) {
             double totalIva = total * 1.21;
             System.out.println("TARIFA CON IVA: $" + totalIva);
        } else { System.out.println("TARIFA: $" + total);}

    }
}
