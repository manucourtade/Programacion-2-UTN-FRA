
package peliculas;
import javax.swing.JOptionPane;

public class Main {


    public static void main(String[] args) {
        
        String valor = JOptionPane.showInputDialog(
                null,
                "Ingrese texto",
                "Entrada",
                3);
        
        
        JOptionPane.showMessageDialog(
                null,
                valor,
                "Mi mensaje",
                2);
    }
    
}
