package claudelibrary;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public abstract class Vuelo {

    protected int capacidadMaxima;
    protected String origen;
    protected boolean motoresActivos;

    public Vuelo(int int1, String string2) {
        this.capacidadMaxima = int1;
        this.origen = string2;
    }

    public Boolean getMotoresActivos() {return this.motoresActivos;}

    public void setMotoresActivos() {
        System.out.println("Motores encendidos!");
        this.motoresActivos = true;
    }

    public int getCapacidadMaxima() {return this.capacidadMaxima;}

    public String getOrigen() {return this.origen.toUpperCase();}

    public abstract ArrayList<Pasaje> getPasajes();

    public static boolean sonIguales(Pasaje pasaje1, Vuelo vuelo2){
        for (Pasaje p : vuelo2.getPasajes()) {
            if (pasaje1.equals(p)) return true;
        }
        return false;
    }

    public void agregar(Pasaje pasaje1) {
        if (this.getPasajes().size() == this.getCapacidadMaxima()) System.out.println("Vuelo lleno!");
        else if (Vuelo.sonIguales(pasaje1, this)) System.out.println("Ya se encuentra en el vuelo:\n" + pasaje1);
        else {
            this.getPasajes().add(pasaje1);
            System.out.println("Se agrego el pasajero al vuelo:\n" + pasaje1);   
        }
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nCAPACIDAD MAXIMA: ").append(this.getCapacidadMaxima()); 
        sb.append("\n");
        sb.append("ORIGEN: ").append(this.getOrigen());
        sb.append("\n");
        sb.append("MOTORES ACTIVO: ").append(this.getMotoresActivos());
        sb.append("\n");
        sb.append("pasajeros:\n");
        
        for (Pasaje p : this.getPasajes()) {
            sb.append(p.toString());
        }
        
        return sb.toString();
    }

}