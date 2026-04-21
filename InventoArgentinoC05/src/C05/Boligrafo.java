/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package C05;

/**
 *
 * @author court
 */
public class Boligrafo {
    final short CANTIDAD_MAXIMA_TINTA = 100;
    String color;
    short tinta;
    
    public Boligrafo(short tinta, String color) {
        this.tinta =  tinta;
        this.color = color;
    }
    public String getColor () {
        return color;
    }
    
    public short getTinta () {
        return tinta;
    }
    
    private void setTinta(short tinta) {
        if (tinta >= 0 && tinta <= CANTIDAD_MAXIMA_TINTA) {
            this.tinta = tinta;
        } else {
            System.out.println("Dato invalido.");
        }
}
    
    public void recargar () {
        setTinta(CANTIDAD_MAXIMA_TINTA); 
    }
    
    public void mostrar () {
        System.out.println("Boligrafo: " + getColor() + " - Cantidad de tinta: " + getTinta());
        System.out.println("-------------------------------");
    }
    
    public String pintar(int gasto) {
        String tintaUsada = "";
        int cantidad;

        if (tinta < gasto) {
            cantidad = tinta;
        } else {
            cantidad = gasto;
        }

        for (int i = 0; i < cantidad; i++) {
            tintaUsada += "*";
        }
        tinta -= cantidad;
        return tintaUsada;
    }

}