package vehiculos;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Automovil extends VehiculoTerrestre {

    private int cantidadPasajeros;

    public Automovil(short short1, short short2, Colores colores3, short short4, int int5) {
        super(short1, short2, colores3, short4);
        this.cantidadPasajeros = int5;
    }

    @Override
    public String toString() {
        return "Automovil{" + super.toString() + "cantidadPasajeros=" + cantidadPasajeros + '}';
    }

}