package modelar;
import modelar.Persona;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        Persona p1 =  new Persona("Lopez", "Jose", 1967);
        p1.edadActual();
        System.out.println(p1.esMayor(43));
        p1.mostrarInfo();
        
        p1.setNombre("Manuel");
        p1.cambiarNombreCompleto("Manuel", "Courtade");
        p1.setAnoNacimiento(2006);
        p1.edadActual();
        System.out.println(p1.esMayor(24));
        p1.mostrarInfo();
    }

}