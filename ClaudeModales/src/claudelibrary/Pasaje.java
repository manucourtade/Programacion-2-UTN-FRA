package claudelibrary;

import java.util.Objects;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Pasaje {

    private String codigoReserva;
    private String nombrePasajero;
    private Categorias categoria;

    public Pasaje() {
        this.codigoReserva = "SIN CODIGO";
        this.nombrePasajero = "SIN NOMBRE";
        this.categoria =  Categorias.ECONOMICA;
    }

    public Pasaje(String string1) {
        this();
        this.codigoReserva = string1;
    }

    public Pasaje(String string1, String string2) {
        this(string1);
        this.nombrePasajero = string2;
    }

    public Pasaje(String string1, String string2, Categorias categorias3) {
        this(string1, string2);
        this.categoria = categorias3;
    }

    public String getCodigoReserva() {return this.codigoReserva;}

    public String getNombrePasajero() { return this.nombrePasajero;}

    public Categorias getCategoria() {return this.categoria;}

    public static Boolean sonIguales(Pasaje pasaje1, Pasaje pasaje2) {
        return pasaje2.getCategoria() == pasaje1.getCategoria() && 
                pasaje1.equals(pasaje2);
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CODIGO RESERVA: ").append(this.getCodigoReserva());
        sb.append("\n");
        sb.append("NOMBRE: ").append(this.getNombrePasajero());
        sb.append("\n");
        sb.append("CATEGORIA: ").append(this.getCategoria());
        sb.append("\n");

        return sb.toString();
    }
    
    @Override
    public boolean equals(Object o) {
        if (o instanceof Pasaje p) {
            return this.getCodigoReserva().equals(p.getCodigoReserva()) 
                    && this.getNombrePasajero().equals(p.getNombrePasajero());
        }
        return false;
    }
    
    @Override
    public int hashCode() { return Objects.hashCode(this.toString());}

}