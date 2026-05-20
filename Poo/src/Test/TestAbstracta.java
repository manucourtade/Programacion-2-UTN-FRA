/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;
import abstracta.*;
/**
 *
 * @author court
 */
public class TestAbstracta {
    public static void main(String[] args) {
        FiguraGeometrica figura = new Rectangulo("Rectangulo 1");
        
        figura.dibujar();
        
        figura = new Cuadrado("Cuadrado 1");
        figura.dibujar();   
        
    }
    
}
