package vehiculos;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Camion extends VehiculoTerrestre {

    private int pesoCarga;

    public Camion(short short1, short short2, Colores colores3, short short4, int int5) {
        super(short1, short2, colores3, short4);
        this.pesoCarga = int5;
    }

    @Override
    public String toString() {
        return "Camion{" + "pesoCarga=" + pesoCarga + '}';
    }

}