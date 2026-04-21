/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas_boligrafo;
import C05.Boligrafo;
/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
    Boligrafo b1 = new Boligrafo ((short)100, "azul");
    Boligrafo b2 = new Boligrafo((short)50, "rojo");

    b1.pintar(40);
    b1.mostrar();
    b1.recargar();
    b2.pintar(25);
    b2.mostrar();
    }
}
