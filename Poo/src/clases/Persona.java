package clases;

public class Persona {
    public String nombre;
    public int edad;
    
    public Persona(){
        System.out.println("Construyendo el obj");
    }
    
    public Persona(String nombre){
        System.out.println("Hola "+nombre+"desde el constructor");
    }
    
    public void mostrarDatos(){
        System.out.println("Tu nombre es: "+nombre);
        System.out.println("Tu edad es: "+edad);
    }
}
