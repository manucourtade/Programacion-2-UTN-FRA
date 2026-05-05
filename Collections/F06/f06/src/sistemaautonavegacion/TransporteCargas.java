package sistemaautonavegacion;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class TransporteCargas {
    private String nombre;        // ✅ instancia
    private int[] cantKm;         // ✅ instancia

    public TransporteCargas() {
        this("NO NAME");
    }

    public TransporteCargas(String nombre) {
        this.nombre = nombre;
        this.cantKm = new int[7];
    }

    public void cargarDia(int dia, int cant) {
        cantKm[dia - 1] = cant;
    }

    public int[] getCantKm() {
        return cantKm;
    }

    public String mostrar() {           // ✅ de instancia
        StringBuilder sb = new StringBuilder();
        sb.append("Semana de ").append(nombre).append("\n");
        for (int i = 0; i < cantKm.length; i++) {
            sb.append("DIA ").append(i + 1).append(": ").append(cantKm[i]).append("\n");
        }
        return sb.toString();
    }
}