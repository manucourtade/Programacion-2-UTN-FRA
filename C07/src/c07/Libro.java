/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package c07;

/**
 *
 * @author court
 */
public class Libro {
    String titulo;
    String autor;
    boolean disponible;
    
    Libro(String titulo, String autor, boolean disponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = disponible;
    }
    
    public String getTitulo () {
        return titulo;
    }
    
    public String getAutor () {
        return autor;
    }
    
    public boolean getDisponible() {
        return disponible;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    public void mostrarInformacion () {
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Autor: " + getAutor());
        if (getDisponible()) System.out.println("Disponible");
        else System.out.println("No disponible");
    }
    
    public boolean prestar () {
        if (disponible) {
            disponible = false;
        return true;
        }
        return false;
    }
    
    
    public boolean devolver () {
        if (!disponible) {
            disponible = true;
            return true;
        }
        return false;
    }
    
    public static void main(String[] args) {
        Libro l1 = new Libro("4 acuerdos", "Miguel Ruiz", true);
        l1.prestar();
        l1.mostrarInformacion();
        l1.devolver();
    }
    
}
