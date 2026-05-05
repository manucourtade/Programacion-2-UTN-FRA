/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package f05;
import PR_CATEGORIA.Producto;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author court
 */
public class Stock {
    Scanner sc = new Scanner(System.in);
    Producto[] producto = new Producto[5];
    
    public static Producto[] agregarProductos(Producto[] p, Producto p1) {
        for (int i = 0; i < p.length; i++) {
            if (p[i] != null) {
                if (p[i].nombre.equalsIgnoreCase(p1.nombre)) p[i].precio += p1.precio;
            }
        }
        return p;
    }
    
    public String capturarNombre(Producto[] p) {
        for (Producto prod : p) {
            System.out.println("Que producto desea buscar: ");
            String productoBuscar = sc.nextLine();
            return productoBuscar;
            }   
        return "No se encotro el producto buscado";
        }
    
    public Producto[] modificarProductos (Producto[] p) {
        int opcion = 0;
        do {
            System.out.println("Ingrese una opcion; ");
            System.out.println("1. Cambiar nombre: ");
            System.out.println("2. Disminuir cantidades: ");
            System.out.println("3. Eliminar producto de la lista: ");
            System.out.println("4. Salir: ");
            opcion = sc.nextInt();
            String nombreCapturado = capturarNombre(p);
            for (Producto prod : p) {
                if (prod.nombre.equals(nombreCapturado)) {
                    if (opcion == 1) {
                        System.out.println("Que nombre le desea colocar?: ");
                        String nombreNuevo = sc.nextLine();
                        prod.nombre = nombreNuevo;
                    } else if(opcion == 2) {
                        /*System.out.println("Cuanta cantidad desea restar?: ");
                        int cantidad = sc.nextInt();
                        prod.
                    */} else if (opcion == 3) prod = null;
                    else break;
                }

                        
            }   
        } while (opcion != 4);
        return p;
    }
        
            
        
    
    public void stockActual(Producto[] p) {
        for (Producto prod : p) {
            System.out.println(Arrays.toString(p));
        }
    }
        
       
    
    
    
    
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
