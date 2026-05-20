package courtade.manuel;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.Objects;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public abstract class Producto {

    private String marca;
    private double precio;
    private LocalDateTime fechaVencimiento;

    public Producto(String marca, double precio) {
        this(marca, precio, LocalDateTime.of(2025, Month.DECEMBER, 9, 20, 18));
    }

    public Producto(String marca, double precio, LocalDateTime fechaVencimiento) {
        this.marca = marca;
        this.precio = precio;
        this.fechaVencimiento = fechaVencimiento;
    }

    public double getPrecio() {
        return this.precio;
    }

    @Override
    public boolean equals(Object o) {
        if (o instanceof Producto p) {
            return this.marca.equals(p.marca) &&
                    this.getPrecio() == p.getPrecio();
        }
        return false;
    }

    @Override
    public String toString() {
        return "Marca: " + this.marca + " - Precio: " + this.getPrecio() +
                " - Fecha Vencimiento: " + this.fechaVencimiento;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 29 * hash + Objects.hashCode(this.marca);
        hash = 29 * hash + (int) (Double.doubleToLongBits(this.precio) ^ (Double.doubleToLongBits(this.precio) >>> 32));
        return hash;
    }
}