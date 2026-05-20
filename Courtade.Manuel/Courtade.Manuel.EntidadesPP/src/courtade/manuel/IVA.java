package courtade.manuel;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public enum IVA {
    GENERAL(0.21),
    REDUCIDO(0.105),
    SUPER_REDUCIDO(0.04),
    EXENTO(0.0);

    private double coeficiente;

    IVA(double coeficiente) {
        this.coeficiente = coeficiente;
    }
    
    public double getCoeficiente() {
        return this.coeficiente;
    }
    public double getCoeficiente(double c) {
        return this.coeficiente * c;
    }

}