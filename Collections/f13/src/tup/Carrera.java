package tup;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Carrera {

    ArrayList<Alumno> alumnosCandidatos = new ArrayList<>();

    public static boolean considerarBusquedas(Alumno a) {
        int materiasAprobadas = 0;
        for (Double nota : a.materias.values()) {
            if (nota > 6) materiasAprobadas++;
        }
        return materiasAprobadas >= 5;
    }
    
   public ArrayList<Alumno> ingresarAlumnos(Alumno a) {
        if (Carrera.considerarBusquedas(a)) alumnosCandidatos.add(a);
        return alumnosCandidatos;
    }
    
    public static double promedioMaterias(Alumno a) {
        if (! Carrera.considerarBusquedas(a)) return 0.0;
        
        double suma = 0.0;
        for (Double nota : a.materias.values()) suma += nota;
        return suma / a.materias.size();
    }
            
    public void obtenerCandidatos(double promedio) {
        ArrayList<String> candidatos = new ArrayList<>();

        for (Alumno a : alumnosCandidatos) {
            if (candidatos.size() >= 20) break;
            if (promedioMaterias(a) >= promedio) {
                candidatos.add(a.getNombre() + " - " + a.getCorreo());
            }
        }
        for (String a : candidatos) System.out.println(a);
        
    }

}