package contrasenas;

import java.util.Random;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Password {
    private String contrasena;

    public boolean esFuerte() {
        StringBuilder sb = new StringBuilder(contrasena);
        if (contrasena.length() >= 8) return true;
        return false;
    }

    public boolean nuevoValor(String string1) {
        StringBuilder sb = new StringBuilder(string1);
        if (string1.length() >= 6) {
            this.contrasena = string1;
            return true;
        }
        return false;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String generarAleatorio(int n1) {
        StringBuilder sb = new StringBuilder();
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        if (n1 >= 6) {
            for (int i = 0; i < 6; i++) {
            int index = random.nextInt(caracteres.length());
            sb.append(caracteres.charAt(index));
            }
            return sb.toString();
        }
        return "La longitud tiene que ser mayor o igual a 6 caracteres";
    }

    public Password(String string1) {
        this.contrasena = contrasena;
    }

    public Password() {
        this.contrasena = generarAleatorio(6);
    }

}