package courtade.manuel;

import java.time.LocalDateTime;
import java.util.Objects;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Galletita extends Producto {

    private Tipo tipo;

    public Galletita(String marca, double precio, LocalDateTime fechaVencimiento, Tipo tipo) {
        super(marca, precio, fechaVencimiento);
        this.tipo = tipo;
    }
    
    @Override
    public String toString() {
        return super.toString() + " - Tipo: " + this.tipo;
    }
    
    @Override
    public boolean equals(Object o) {
        if (o instanceof Galletita g) {
            return super.equals(g) && g.tipo == this.tipo;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 43 * hash + Objects.hashCode(this.tipo);
        return hash;
    }

}