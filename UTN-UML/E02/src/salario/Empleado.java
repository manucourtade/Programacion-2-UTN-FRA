package salario;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Empleado {
    private int DNI;
    private String nombre;
    private String apellido;
    private double salarioBase;
    private String estadoCivil;
    private int cantHijos;

    public Empleado(int DNI, String nombre, String apellido, double salarioBase) {
        this.DNI = DNI;
        this.nombre = nombre;
        this.apellido = apellido;
        this.salarioBase = salarioBase;
    }

    public void setCantHijos(int cantHijos) { this.cantHijos = cantHijos; }
    public void setEstadoCivil(String estadoCivil) { this.estadoCivil = estadoCivil; }

    public double calcExtraPorHijo(int cantHijos) {
        double extra = 0;
        for (int i = 0; i < cantHijos; i++) {
            if (extra >= salarioBase * 0.15) break; // tope del 15%
            extra += salarioBase * 0.04;
        }
        return extra;
    }

    public double descontarSoltero(String estadoCivil) {
        if (estadoCivil.equalsIgnoreCase("Soltero")) {
            return salarioBase * 0.40; // devuelve el monto a descontar
        }
        return 0;
    }

    public double obtenerSalarioFinal() {
        double extra = calcExtraPorHijo(cantHijos);
        double descuento = descontarSoltero(estadoCivil);
        double salarioFinal = salarioBase + extra - descuento;
        System.out.println(nombre + " " + apellido + " - Salario final: " + salarioFinal);
        return salarioFinal;
    }
}