package cursitos;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Alumnos {

    String nombre;
    String dni;
    ArrayList<Double> notas;
    
    public Alumnos(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
        this.notas = new ArrayList<Double>();
    }
    
    public void crearNotas(double num1, double num2, double num3) {
        notas.add(num1);
        notas.add(num2);
        notas.add(num3);
    }
    public double calcularPromedio() {
        double suma = 0;
        for (int i = 0; i < notas.size(); i++) {
            suma += notas.get(i);
        }
        return suma / notas.size();
    }



}