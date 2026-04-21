/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package c07;

/**
 *
 * @author court
 */
import c07.Libro;
public class Lector {
    String lector;
    Libro libroPrestado;
    
    Lector(String lector) {
        this.lector = lector;
    }

    public boolean tomarPrestado (Libro libro) {
        if (libro.prestar()) {
            this.libroPrestado = libro;
            return true;
        }
        return false;
    }
    
    public boolean devolverLibro(Libro libro) {
        if (libro.devolver()) {
            this.libroPrestado = null;
            return true;
        }
        return false;
    }
    
    public void mostrarInformacion () {
        System.out.println("Lector: " + lector);
        if (libroPrestado != null) {
            libroPrestado.mostrarInformacion();
        }
        else System.out.println("No tiene libro prestado");
    }
    
    public static void main(String[] args) {
    Lector l1 = new Lector("Manuel");
    Libro libro1 = new Libro("4 acuerdos", "Miguel Ruiz", true);

    l1.tomarPrestado(libro1);
    l1.mostrarInformacion();

}
}
