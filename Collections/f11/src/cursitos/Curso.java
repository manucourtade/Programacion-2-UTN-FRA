package cursitos;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Curso {

    String cod;
    String titulo;
    int cantHoras;
    HashMap<String, Alumnos> alumnos;
    
    public Curso(String cod, String titulo, int cantHoras) {
        this.cod = cod;
        this.titulo = titulo;
        this.cantHoras = cantHoras;
        this.alumnos = new HashMap<String, Alumnos>();
    }
    
    public void mostrar() {
        System.out.println("Codigo: " + this.cod + " - Titulo: " + this.titulo + " - Horas: " + this.cantHoras);
        for (Alumnos a : alumnos.values()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Alumno: ").append(a.nombre);
            sb.append(" - DNI: ").append(a.dni);
            sb.append(" - Promedio: ").append(a.calcularPromedio());
            System.out.println(sb.toString());
        }
    }
    
    public void agregarAlumnos(Alumnos a) {
        alumnos.put(a.dni, a);
    }
    public ArrayList buscarAlumnosPorEncimaDe(double promedio) {
        ArrayList<Alumnos> resultado = new ArrayList<>();
        for (Alumnos a : alumnos.values()) {
            if (a.notas.size() >= 2 && a.calcularPromedio() > promedio) resultado.add(a);
        }
        return resultado;
        
            
    }

}