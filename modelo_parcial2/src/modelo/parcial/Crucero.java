package modelo.parcial;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Crucero extends Barco {

    private ArrayList<Pasajero> pasajeros;

    public Crucero(int int1, String string2) {
        super(int1, string2);
    }
    
    @Override
    public ArrayList<Pasajero> getPasajeros() {
        return this.pasajeros;
    }

    @Override
    public void ingresar(Pasajero p1) {
        if (this.pasajeros.size() >= this.cantMaxPasajeros) System.out.println("Crucero lleno!!!");
        else if (this.pasajeros.contains(p1)) System.out.println("Ya se encuentra este pasajero en el crucero.");
        else this.pasajeros.add(p1);
    }

}