package impresora;
import java.util.Date;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Impresora {

    private String estado = "Apagada";
    private int cantHojas = 0;
    private int nivelTinta = 100;

    public int nivelSegunCantCaracteres(String string1) {
        return string1.length();
    }

    public int recargarBandeja(int int1) {
        if (int1 < 0) return cantHojas;
        if (cantHojas > 35) {
            cantHojas -= int1;
            System.out.println("El maximo de hojas por bandeja es de 35");
            return cantHojas;
        }
        cantHojas+= int1;
    
        return cantHojas;
    }


}