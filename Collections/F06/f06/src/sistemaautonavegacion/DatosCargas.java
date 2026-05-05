package sistemaautonavegacion;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class DatosCargas {

    // Carga un día/cantidad en cada transporte y devuelve la matriz resultante
    public int[][] guardarDatos(TransporteCargas[] transportes, int dia, int cant) {
        int[][] arrayCargas = new int[transportes.length][7];

        for (int i = 0; i < transportes.length; i++) {
            transportes[i].cargarDia(dia, cant);
            arrayCargas[i] = transportes[i].getCantKm();
        }

        return arrayCargas;
    }

    // Devuelve el transporte con mayor suma de km en la semana
    public TransporteCargas masKm(TransporteCargas[] tc) {
        TransporteCargas mayor = tc[0];
        int maxSuma = sumar(tc[0].getCantKm());

        for (int i = 1; i < tc.length; i++) {
            int suma = sumar(tc[i].getCantKm());
            if (suma > maxSuma) {
                maxSuma = suma;
                mayor = tc[i];
            }
        }

        return mayor;
    }

    private int sumar(int[] arr) {
        int total = 0;
        for (int v : arr) total += v;
        return total;
    }
    
    // Devuelve el transporte con más km en un día dado (1-7)
public TransporteCargas masKmDia(TransporteCargas[] tc, int dia) {
    TransporteCargas mayor = tc[0];
    int maxKm = tc[0].getCantKm()[dia - 1];

    for (int i = 1; i < tc.length; i++) {
        int kmDia = tc[i].getCantKm()[dia - 1];
        if (kmDia > maxKm) {
            maxKm = kmDia;
            mayor = tc[i];
        }
    }

    return mayor;
    }
}

