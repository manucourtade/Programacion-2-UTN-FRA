package remax;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
       Inmobiliaria p1 = new Inmobiliaria();
       p1.agegarPropiedades("Bulnes 1331", 675000.00, Tipo.Depto);
       p1.cantidadDePropiedadesSegunTipo(Tipo.Depto);
       System.out.println(p1.mostrar());
        
    }

}