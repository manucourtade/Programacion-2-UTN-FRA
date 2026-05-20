import java.util.Scanner;

public class Main {
    /**
     * 
     * @author "manu" 
     */
    public static void main(String [] args){
      Scanner leer = new Scanner(System.in);
      
        System.out.print("Ingrese el valor de venta: ");
        double vv = leer.nextDouble();
        
        double igv = vv * 0.18;
        double pv = vv + igv;
        
        System.out.println("Valor de venta: "+ vv);
        System.out.println("IGV: "+ igv);
        System.out.println("El precio de venta es: " + pv);
    }
}
