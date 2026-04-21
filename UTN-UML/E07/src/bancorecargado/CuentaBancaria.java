package bancorecargado;

import java.util.Date;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class CuentaBancaria {

    private String titular;
    private Date fechaDeApertura;
    private String CBU;
    private String tipo;
    private double saldo = 0;
    
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Date getFechaDeApertura() {
        return fechaDeApertura;
    }

    public void setFechaDeApertura(Date fechaDeApertura) {
        this.fechaDeApertura = fechaDeApertura;
    }

     public String obtenerSaldoActual() {
        return "Saldo actual: " + saldo;
    }

    public double depositar(double double1) {
        return saldo += double1; 
    }

    public double extraer(double double1) {
        saldo -= double1;
        if (saldo < 0) {
            if (!tipo.equalsIgnoreCase("cuenta corriente")) {
                System.out.println("Solo las cuentas corrientes pueden quedar en negativo!");
                saldo += double1;
                return saldo;
            }
        }
        return saldo;
    }
    public String getCBU() {
        return CBU;
    }

    public void setCBU(String CBU) {
        this.CBU = CBU;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getSaldo() {
        return saldo;
    }
    
    public void ultimosDigitiosCBU() {
        StringBuilder sb = new StringBuilder(CBU);
        sb.reverse();
        String ultimos = sb.substring(0, 3);
        System.out.println(ultimos);
    }

}