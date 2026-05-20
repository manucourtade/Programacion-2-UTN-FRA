
import java.time.LocalDateTime;
import courtade.manuel.*;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author court
 */
public class Main {
    public static void main(String[] args) {
        Producto alfa1 = new Alfajor("Tiabusi", Sabor.CHOCOLATE, 500.0);
        Alfajor alfa2 = new Alfajor("Tiabusi", Sabor.CHOCOLATE, 500.0);
        Galletita galle1 = new Galletita("Tiabusi", 500.0, LocalDateTime.of(2026, 1, 1, 23, 59), Tipo.SURTIDAS);
        Producto galle2 = new Galletita("Tiabusi", 500.0, LocalDateTime.of(2025, 12, 31, 23, 59), Tipo.SURTIDAS);
        Alfajor alfa3 = new Alfajor("Capi del espacio", Sabor.CHOCOLATE, 1500.0);
        Galletita galle3 = new Galletita("Don Saturno", 2000.0, LocalDateTime.of(2026, 10, 15, 13, 44), Tipo.BISCOCHITOS);

        

        Alfajor alfa4 = new Alfajor("Capi del espacio", Sabor.CHOCOLATE, 2000.0);
        Galletita galle4 = new Galletita("Don Saturno", 2000.0, LocalDateTime.of(2026, 1, 31, 18, 29), Tipo.BISCOCHITOS);
        Alfajor alfa5 = new Alfajor("Capi del espacio", Sabor.BLANCO, 2000.0);
        Item item1 = new Item(alfa1, 5);
        Item item2 = new Item(alfa2);
        Item item3 = new Item(galle1);
        Item item4 = new Item(galle2, 2);
        Item item5 = new Item(alfa3);
        Item item6 = new Item(galle3);
        Item item7 = new Item(alfa4);
        Item item8 = new Item(galle4, 3);
        Item item9 = new Item(alfa5, 1);
        Factura facturaC = new Factura("Kioscardo", IVA.GENERAL);
        facturaC.agregar(item1);
        facturaC.agregar(item2);
        facturaC.agregar(item3);
        facturaC.agregar(item4);
        facturaC.agregar(item5);
        facturaC.agregar(item6);
        facturaC.agregar(item7);
        facturaC.agregar(item8);
        facturaC.agregar(item9);
        System.out.println(facturaC);
        Factura facturaB = new Factura("AutoServicio", IVA.REDUCIDO);
        facturaB.agregar(new Item(new Alfajor("Tiabusi", Sabor.CHOCOLATE, 505.0)));
        facturaB.agregar(new Item(new Alfajor("Tiabusi", Sabor.BLANCO, 505.0), 3));
        facturaB.agregar(new Item(new Alfajor("Capi del espacio", Sabor.CHOCOLATE, 2080.0), 6));
        facturaB.agregar(new Item(new Galletita("Don Saturno", 2500.0, LocalDateTime.of(2027, 9, 12, 20, 18),
        Tipo.BISCOCHITOS)));
        facturaB.agregar(new Item(new Galletita("Don Saturno", 2500.0, LocalDateTime.of(2018, 9, 12, 20, 18),
        Tipo.BISCOCHITOS)));
        facturaB.agregar(new Item(new Galletita("Tiabusi", 1900.0, LocalDateTime.of(2026, 5, 5, 5, 5), Tipo.SURTIDAS), 4));

        System.out.println(facturaB);
    }
}
