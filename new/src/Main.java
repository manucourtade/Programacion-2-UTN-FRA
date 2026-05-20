/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import claudelibrary.*;
/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
        Pasaje pa0 = new Pasaje();
        Pasaje pa1 = new Pasaje("RES001");
        Pasaje pa2 = new Pasaje("RES002", "Gomez");
        Pasaje pa3 = new Pasaje("RES001", "Gomez", Categorias.PRIMERA_CLASE);
        Pasaje pa4 = new Pasaje();
        Pasaje pa5 = new Pasaje("RES003", "Lopez", Categorias.BUSINESS);
        Pasaje pa6 = new Pasaje("RES003", "Lopez", Categorias.ECONOMICA);
        String pa7 = "pasaje7";

        boolean sonIguales = Pasaje.sonIguales(pa0, pa4);
        if(sonIguales) {
            System.out.println("Los pasajes 0 y 4, son iguales");
            System.out.println(pa0.toString());
        }

        sonIguales = pa4.equals(pa0);
        if(sonIguales) {
            System.out.println("Los pasajes 0 y 4, son iguales");
            System.out.println(pa4.toString());
        }

        if(pa1.equals(pa3)) {
            System.out.println("Los pasajes 1 y 3, son iguales");
            System.out.println(pa1.toString());
            System.out.println();
        }

        if(!Pasaje.sonIguales(pa5, pa6)) {
            System.out.println("Los pasajes 5 y 6, NO son iguales");
        }

        if(!pa2.equals(pa7)) {
            System.out.println("Los pasajes 2 y 7, NO son iguales");
        }

        System.out.println("Codigo hash pasaje 5: " + pa5.hashCode());
        System.out.println("Codigo hash pasaje 6: " + pa6.hashCode());
        System.out.println();

        VueloNacional vn = new VueloNacional(3, "Aeroparque", "AEP");
        VueloInternacional vi = new VueloInternacional(4, "Ezeiza", "Brasil", 2);

        vn.agregar(pa0);
        vn.agregar(pa1);
        // REPETIDO
        vn.agregar(pa4);
        vn.agregar(pa2);
        // NO HAY LUGAR
        vn.agregar(pa3);

        System.out.println();
        System.out.println(vn);

        vi.agregar(pa5);
        vi.agregar(pa6);

        if(Vuelo.sonIguales(pa5, vi)) {
            System.out.println("El pasaje ya esta en el vuelo:");
            System.out.println(pa5);
        }

        System.out.println(vi);
    }
}
