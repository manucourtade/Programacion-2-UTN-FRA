package tup;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {
    public static void main(String[] args) {
        Alumno a1 = new Alumno("Manuel", "courtademanuel@outlook.es");
        a1.agregarMaterias("Programacion II", 9);
        a1.agregarMaterias("Ingles II", 7); 
        a1.agregarMaterias("Probabilidad y Estadistica", 7); // cambié a 7
        a1.agregarMaterias("Base de datos I", 7);
        a1.agregarMaterias("Fisica", 10);

        System.out.println("Materias: " + a1.materias);
        System.out.println("Considera busquedas: " + Carrera.considerarBusquedas(a1));
        System.out.println("Promedio: " + Carrera.promedioMaterias(a1));

        Carrera tup = new Carrera();
        tup.ingresarAlumnos(a1);
        System.out.println("Alumnos en lista: " + tup.alumnosCandidatos.size());
        tup.obtenerCandidatos(6);
    }
}