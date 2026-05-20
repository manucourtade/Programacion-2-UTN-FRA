import java.util.Scanner;

public class estruc{
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        System.out.println("Ingrese un numero: ");
        int n = leer.nextInt();
        
        if(n != 0){
            if(n > 0){
                if(n % 2 == 0){
                    System.out.printf("%d, ES UN PAR POSITIVO", n);
                } else{
                    System.out.printf("%d, ES UN IMPAR POSITIVO", n);
                    }
                } else{
                    if(n % 2 == 0){
                        System.out.printf("%d, ES UN PAR NEGATIVO", n);
                } else{
                    System.out.printf("%d, ES UN IMPAR NEGATIVO", n);
                        }
                        }
        } else{
            System.out.println("0 ES NEUTRO");
        }
    }
}