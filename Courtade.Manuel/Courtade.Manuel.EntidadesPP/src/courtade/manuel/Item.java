package courtade.manuel;

import java.util.Objects;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Item {

    private Producto producto;
    private int cantidad;

    public Item(Producto producto) {
        this.producto = producto;
        this.cantidad = 1;
    }

    public Item(Producto producto, int cantidad) {
        this(producto);
        this.cantidad = cantidad;
    }

    public double getSubTotal() {
        return producto.getPrecio() * this.cantidad;
    }

    public void incrementar() {
        this.cantidad++;
    }
    

    @Override
    public boolean equals(Object o) {
        if (o instanceof Item a) {
            return a.producto.equals(this.producto); 
        }
        return false;
    }
    
    @Override
    public String toString() {
        return this.producto + " - SubTotal: (x " + this.cantidad + ") $" + this.getSubTotal();
    }


    @Override
    public int hashCode() {
        int hash = 3;
        hash = 71 * hash + Objects.hashCode(this.producto);
        hash = 71 * hash + this.cantidad;
        return hash;
    }
}