/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package f08;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
/**
 *
 * @author court
 */
public class numLocos2 {
    public static void main(String[] args) {
        ArrayList<Integer> arrayRandom = new ArrayList<>();
        Queue<Integer> queueRandom = new PriorityQueue<>();
        Stack<Integer> stackRandom = new Stack();
        Random rm = new Random();
        boolean tieneZero;
        do {
            tieneZero = true;
            
            for (int i : arrayRandom) {
                int numeroRandom = rm.nextInt(100 - (-100) + (-100));
                arrayRandom.add(numeroRandom);
            }
            for (int i : queueRandom) {
                int numeroRandom = rm.nextInt(100 - (-100) + (-100));
                queueRandom.add(numeroRandom);
            }
            for (int i : stackRandom) {
                int numeroRandom = rm.nextInt(100 - (-100) + (-100));
                stackRandom.add(numeroRandom);
            }
            
            System.out.println(arrayRandom);
            System.out.println(queueRandom);
            System.out.println(stackRandom);
            
            Collections.sort(arrayRandom, Collections.reverseOrder());
            for (int i = 0; i < arrayRandom.size(); i++) {
                if (arrayRandom.get(i) > 0) {
                    System.out.println(arrayRandom.get(i));
                    System.out.println(queueRandom);
                    System.out.println("");
                }
            }
  
            
            for (int i = 0; i < 10; i++) {
                
            }
            
            tieneZero = false;
            
        } while (tieneZero);
        
    }
    
        // TODO code application logic here
    
}
