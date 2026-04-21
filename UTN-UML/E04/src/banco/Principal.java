package banco;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        CuentaBancaria c1 = new CuentaBancaria();
        c1.setCBU("00000324349101999");
        c1.setTipo("cuenta de ahorro");
        c1.depositar(5000);
        System.out.println(c1.obtenerSaldoActual());
        c1.extraer(4000);
        System.out.println(c1.obtenerSaldoActual());
        c1.extraer(3000);
        System.out.println(c1.obtenerSaldoActual());
        c1.ultimosDigitiosCBU();
        
    }

}