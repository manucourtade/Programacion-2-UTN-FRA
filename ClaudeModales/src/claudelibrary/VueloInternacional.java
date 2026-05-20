package claudelibrary;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class VueloInternacional extends Vuelo {

    protected ArrayList<Pasaje> pasajes;
    protected String paisDestino;
    protected int cantidadTripulantes;

    public VueloInternacional(int int1, String string2, String string3, int int4) {
        super(int1, string2);
        this.pasajes = new ArrayList<>();
        this.paisDestino = string3;
        this.cantidadTripulantes = int4;
    }
    
    @Override
    public ArrayList<Pasaje> getPasajes() {return this.pasajes;}

    @Override
    public String getOrigen() { return "Vuelo internacional con origen: " + super.getOrigen();}

    @Override
    public String toString() {
        return super.toString() + "\nPAIS DESTINO: " + this.paisDestino 
                + "\nCANTIDAD TRIPULANTES: " +this.cantidadTripulantes;
    }

}