package modelar;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Persona {

    private String apellido;
    private String nombre;
    private int anoNacimiento;
    
    public Persona(String apellido, String nombre, int anoNacimiento) {
        this.apellido = apellido;
        this.nombre = nombre;
        this.anoNacimiento = anoNacimiento;
    }
    
    public String nombreCompleto() {
        return "Nombre: " + nombre + " Apellido: " + apellido;
    }

    public int edadActual() {
        return 2026 - anoNacimiento ;
    }
    public boolean esMayor(int int1) {
        if (edadActual() < int1 || edadActual() == int1) return false;
        return true;
    }

    public void setNombre(String string1) {
        this.nombre = string1;
    }
    public void setAnoNacimiento(int ano) {
        this.anoNacimiento = ano;
    }
    public void setApellido(String string1) {
        this.apellido = string1;
    }

    public void cambiarNombreCompleto(String string1, String string2) {
        setNombre(string1);
        setApellido(string2);
    }

    public void mostrarInfo() {
        System.out.println("Nombre completo: " + nombre + " " + apellido);
        System.out.println("Edad actual: " + edadActual());
    }

}