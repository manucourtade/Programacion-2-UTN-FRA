package robot;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        Persona p1 = new Persona("Manuel");
        Robot r1 = new Robot("META AI");
        r1.saludar();
        r1.saludar(p1);
    }

}