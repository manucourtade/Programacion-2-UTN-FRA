package vehiculos;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Moto extends VehiculoTerrestre {

    private short cilindrada;

    public Moto(short short1, short short2, Colores colores3, short short4) {
        super(short1, short2, colores3, (short) 0);
        this.cilindrada = short4;
    }

    @Override
    public String toString() {
        return "Moto{" + "cilindrada=" + cilindrada + '}';
    }

}