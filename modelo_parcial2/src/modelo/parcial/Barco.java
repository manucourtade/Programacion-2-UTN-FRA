package modelo.parcial;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public abstract class Barco {

    protected int cantMaxPasajeros;
    protected Boolean motorEncedido;
    protected String destino;

    public Barco(int cantMaxPasajeros, String destino) {
        this.cantMaxPasajeros = cantMaxPasajeros;
        this.destino = destino;
    }

    public abstract ArrayList<Pasajero> getPasajeros();

    public String getDestino() {
        return this.destino;
    }

    public abstract void ingresar(Pasajero p1);

    public boolean encenderMotor() {
        this.motorEncedido = true;
        return true;
    }

}