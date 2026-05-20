/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;
import interfaces.*;
/**
 *
 * @author court
 */
public class TestInterface {
    public static void main(String[] args) {
        BaseDatos datos = new ImplementarMySQL();
        datos.actualizar();
    }
}
