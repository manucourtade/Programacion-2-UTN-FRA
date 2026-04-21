package robot;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Robot {

    private String nombre;

    public Robot(String nombre) {
        this.nombre = nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void saludar() {
        System.out.println("Hola mi nombre es " + getNombre() + ". ¿En qué puedo ayudarte?");
    }

    public String getNombre() {
        return nombre;
    }
    public void saludar(Persona persona1) {
        System.out.println("Hola " + persona1.getNombre() + ", mi nombre es " + getNombre() + ".¿En qué puedo ayudarte?");
    }

}