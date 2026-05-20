package modelo.parcial;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Transatlantico extends Barco implements ServicioComedor{

    private ArrayList<Pasajero> pasajeros;

    public Transatlantico(int cantMaxPasajeros, String destino) {
       super(cantMaxPasajeros, destino);
       this.pasajeros = new ArrayList<>();
    }
    
   @Override
   public void servirComida(String string1){
       StringBuilder sb = new StringBuilder();
       sb.append("COMIDA SERVIDA:\n");
       sb.append(string1);
       sb.append("-----------------------------");
       System.out.println(sb.toString());
   }
   
    @Override
    public void ingresar(Pasajero p1) {
        if (this.pasajeros.size() >= this.cantMaxPasajeros) System.out.println("Transatlantico lleno!!!");
        else if (this.pasajeros.contains(p1)) System.out.println("Ya se encuentra este pasajero en el transatlantico.");
        else this.pasajeros.add(p1);
    }
    
    @Override
    public ArrayList<Pasajero> getPasajeros() {
        return this.pasajeros;
    }

}