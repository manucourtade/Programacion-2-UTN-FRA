/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package d01;

import java.util.Date;

/**
 *
 * @author court
 */
public class Cosa {
    private int entero;
    private String cadena;
    private Date fecha;
    
    public void establecerValor(int entero) {
        this.entero = entero;
    }
    
    public void establecerValor(String cadena) {
        this.cadena = cadena;
    }
    
    public void establecerValor(Date fecha) {
        this.fecha = fecha;
    }
    
    public String mostrar() {
        return entero + " - " + cadena + " - " + fecha.toLocaleString();
    }
    
    public static String mostrar(Cosa c){
        return c.mostrar();
    }
    
    public static void main(String[] args) {
        Cosa c = new Cosa();
        Date hoy = new Date();
        
        c.establecerValor(10);
        c.establecerValor("Hola Mundo");
        c.establecerValor(hoy);
     
        System.out.println(c.mostrar());
        System.out.println(Cosa.mostrar(c));
    }
    
}
