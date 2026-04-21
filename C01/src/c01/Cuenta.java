/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package c01;

/**
 *
 * @author court
 */
public class Cuenta {
    private String titular;
    private double cantidad;
    
    
    Cuenta(String titular, double cantidad) {
        this.titular = titular;
        this.cantidad = cantidad;
}
    
    public String getTitular() {
        return titular;
    }
    
    public double getCantidad () {
        return cantidad;
    }
    
    public String mostrar () {
        return "Titular: " + getTitular() + " - Saldo: " + getCantidad();
    }
    
    public double ingresar (double monto) {
        if (monto >= 0) {
            cantidad += monto;
        }
        return cantidad;
    }
    
    public double retirar (int monto) {
        return cantidad -= monto;
    }
    
    
    public static void main(String[] args) {
        Cuenta c1 = new Cuenta("Manuel Courtade", 20000);
        
        System.out.println(c1.mostrar());
        c1.ingresar(1500);
        System.out.println(c1.mostrar());
        
        c1.retirar(18500);
        System.out.println(c1.mostrar());
    }
    
}
