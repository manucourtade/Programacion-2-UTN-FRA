package salario;
import salario.Empleado;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        Empleado e1 = new Empleado(47633587, "Manuel", "Courtade", 25000);
        Empleado e2 = new Empleado(47276660, "Catalina", "Games", 20000);
        Empleado e3 = new Empleado(18506499, "Maria Betina", "Vazquez", 15000);

        e1.setCantHijos(2);
        e1.setEstadoCivil("Soltero");
        e1.obtenerSalarioFinal();

        e2.setCantHijos(2);
        e2.setEstadoCivil("Viuda");    
        e2.obtenerSalarioFinal();

        e3.setCantHijos(5);
        e3.setEstadoCivil("Soltero");
        e3.obtenerSalarioFinal();
    }
    

}