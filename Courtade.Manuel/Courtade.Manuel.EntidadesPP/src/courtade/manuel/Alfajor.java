package courtade.manuel;

import java.time.LocalDateTime;
import java.util.Objects;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Alfajor extends Producto {

    private Sabor sabor;

    public Alfajor(String marca, Sabor sabor, double precio) {
        super(marca, precio);
        this.sabor = sabor;
    }

    public Alfajor(String marca, Sabor sabor, double precio, LocalDateTime fechaVencimiento) {
        super(marca, precio, fechaVencimiento);
        this.sabor = sabor;
    }
    
    @Override
    public String toString() {
        return super.toString() + " - Sabor: " + this.sabor;
    }
    
    @Override
    public boolean equals(Object o) {
        if (o instanceof Alfajor a) {
            return super.equals(a) && this.sabor == a.sabor;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 71 * hash + Objects.hashCode(this.sabor);
        return hash;
    }

}