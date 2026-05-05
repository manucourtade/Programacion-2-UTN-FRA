package tup;
import java.util.HashMap;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Alumno {

    private String nombre;
    private String correo;
    HashMap<String, Double> materias;

    Alumno(String string1, String string2) {
        this.nombre = string1;
        this.correo = string2;
        this.materias = new HashMap<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    
    public HashMap<String, Double> agregarMaterias(String materia, double nota) {
        materias.put(materia, nota);
        return materias;
    }
    
}