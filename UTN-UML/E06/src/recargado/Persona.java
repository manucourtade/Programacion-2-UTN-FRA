package recargado;

import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Persona {

    private String apellido;
    private String nombre;
    private Date fechaNacimiento;
    private String domicilio;

    public String nombreCompleto() {
        return "Nombre: " + nombre + " Apellido: " + apellido;
    }



    public int edadActual(Date fechaNacimiento) {
        if (fechaNacimiento == null) return 0;

        // Formato para extraer año, mes y día (YYYYMMDD)
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

        int fechaNac = Integer.parseInt(sdf.format(fechaNacimiento));
        int fechaHoy = Integer.parseInt(sdf.format(new Date()));

        // La diferencia dividida por 10000 da la edad en años
        return (fechaHoy - fechaNac) / 10000;
    }

    public void setNombre(String string1) {
        this.nombre = string1;
    }
    public void setfechaNacimiento(String fecha) {
        
    }
    public void setApellido(String string1) {
        this.apellido = string1;
    }


    public boolean esMayor(int int1) {
        //if (edadActual() < int1 || edadActual() == int1) return false;
        return true;
    }

    public void cambiarNombre(String string1) {
        // Método a resolver...
    }

    public void cambiarApellido(String string1) {
        // Método a resolver...
    }

    public void cambiarNombrCompl(String string1, String string2) {
        // Método a resolver...
    }

    public void mostrarInfo() {
        // Método a resolver...
    }

}