package claudelibrary;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class VueloNacional extends Vuelo {

    protected ArrayList<Pasaje> pasajes;
    protected String codigoAeropuerto;

    public VueloNacional(int int1, String string2, String string3) {
        super(int1, string2);
        this.pasajes = new ArrayList<>();
        this.codigoAeropuerto = string3;
    }
    
    @Override
    public ArrayList<Pasaje> getPasajes() {return this.pasajes;}
    
    @Override
    public String getOrigen() { return "Vuelo nacional con origen: " + super.getOrigen();}
    
    @Override
    public String toString() {
        return super.toString() + "CODIGO AEROPUERTO: " + this.codigoAeropuerto + "\n";
    }

}