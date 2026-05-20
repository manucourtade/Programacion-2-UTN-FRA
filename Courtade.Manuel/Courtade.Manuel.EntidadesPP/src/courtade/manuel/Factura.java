package courtade.manuel;

import java.time.LocalDateTime;
import java.util.ArrayList;
/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Factura {

    private String razonSocial;
    private LocalDateTime fecha;
    private ArrayList<Item> items;
    private IVA iva;

    private Factura() {
        this.items = new ArrayList<>();
        this.fecha = LocalDateTime.now();
    }

    public Factura(String razonSocial, IVA iva) {
        this();
        this.razonSocial = razonSocial;
        this.iva = iva;
    }

    public int buscar(Item it) {
        for (int i = 0; i < items.size(); i++) {
            if (it.equals(items.get(i))) return i;
        }
        return -1;
    }

    public void agregar(Item it) {
        int pos = this.buscar(it);
        if (pos == -1) items.add(it);
        else items.get(pos).incrementar(); 
    }
    
    @Override
    public String toString() {
        double total = 0;
        StringBuilder sb = new StringBuilder();
        sb.append("Razon Social: ").append(razonSocial).append("\n");
        sb.append("Fecha: ").append(fecha.toLocalDate()).append("\n");
        sb.append("IVA: ").append(iva).append("\n");
        sb.append("DETALLE\n");
        for (int i = 0; i < items.size(); i++) {
            sb.append(i + 1).append(") ").append(items.get(i)).append("\n");
            total += items.get(i).getSubTotal();
        }
        total = total * (1 + iva.getCoeficiente()); 
        sb.append("TOTAL: $").append(total);
        sb.append("\n");
        return sb.toString();
    }

}