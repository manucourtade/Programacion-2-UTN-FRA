package contrasenas;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        Password p1 =  new Password();
        System.out.println(p1.getContrasena());
        p1.nuevoValor("Palmeiras123_");
        System.out.println(p1.getContrasena());
        System.out.println(p1.esFuerte());
        
    }

}