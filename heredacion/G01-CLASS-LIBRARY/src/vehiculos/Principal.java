package vehiculos;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
         VehiculoTerrestre v1 = new Moto((short)2, (short)0, Colores.NEGRO, (short)650);
         VehiculoTerrestre v2 = new Automovil((short)4, (short)4, Colores.AZUL, (short)6, 5);
         VehiculoTerrestre v3 = new Camion((short)8, (short)2, Colores.BLANCO, (short)18, 4500);
         
         System.out.println(v1);
         System.out.println(v2);
        System.out.println(v3);
    }

}