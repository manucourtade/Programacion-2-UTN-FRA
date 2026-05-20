import java.util.Scanner;


public class EsVocal {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        System.out.println("Ingrese un numero de la semana: ");
        int dia = leer.nextInt();
        
        String nombreDia = null;
        
        switch (dia){
            case 1:
                nombreDia = "Domingo";
                break;
            case 2:
                nombreDia = "Lunes";
                break;
            case 3:
                nombreDia = "Martes";
                break;
            default:
                System.out.println("NOOOOOOOOOOO");
                
        }
        System.out.println("El dia es "+ nombreDia);
                    
        
        
    }
    
}
