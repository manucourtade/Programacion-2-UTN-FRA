package vehiculos;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class VehiculoTerrestre {

    private short cantidadRuedas;
    private short cantidadPuertas;
    private Colores color;
    private short cantidadMarchas;

    public VehiculoTerrestre(short short1, short short2, Colores colores3, short short4) {
        this.cantidadRuedas = short1;
        this.cantidadPuertas = short2;
        this.color = colores3;
        this.cantidadMarchas = short4;
    }

    @Override
    public String toString() {
        return "VehiculoTerrestre{" + "cantidadRuedas=" + cantidadRuedas + ", cantidadPuertas=" + cantidadPuertas + ", color=" + color + ", cantidadMarchas=" + cantidadMarchas + '}';
    }

}