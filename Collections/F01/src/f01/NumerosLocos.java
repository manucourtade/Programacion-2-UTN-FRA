/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package f01;
import java.util.Random;
import java.util.Arrays;
/**
 *
 * @author court
 */
public class NumerosLocos {
    
    public static void main(String[] args) {
        Random random = new Random();
        int [] numRandoms = new int[20];
        boolean contieneZero;
        do {
            contieneZero = false;
            for (int i = 0; i < numRandoms.length; i++) {
                numRandoms[i] = random.nextInt(100 - (-100) + (-100));
                if (numRandoms[i] == 0) {
                    contieneZero = true;
                }
            }
            
            System.out.println(Arrays.toString(numRandoms));
            
        } while (contieneZero);
    }
    
}
