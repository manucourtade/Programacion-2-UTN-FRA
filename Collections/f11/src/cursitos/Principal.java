package cursitos;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        Alumnos a1 = new Alumnos("47633587", "Manuel Courtade");
        a1.crearNotas(6, 8, 9);
        System.out.println(a1.calcularPromedio());
        
        Curso c1 = new Curso("119960", "Backend", 240);
        c1.agregarAlumnos(a1);
        
        c1.mostrar();
        
    }

}