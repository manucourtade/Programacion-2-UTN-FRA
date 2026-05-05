package agendas;

/**
* Código generado por la app UXFtoJava by Charly Cimino
* @see https://github.com/CharlyCimino/uxf-to-java
*/
public class Principal {

    public static void main(String[] args) {
        Agenda a = new Agenda();
        a.agregarPersona("47633587", "Manuel", "Courtade", "Bulnes 1331 Palermo");
        a.agregarPersona("47276660", "Catalina", "Games", "Donado 2021 Villa Urquiza");
        a.agregarPersona("40324153", "Franco", "Regueiro Vazquez", "Thompsen 733 Caballito");
        
        System.out.println(a.listarPersonas());
        System.out.println(a.buscarPersona("47276660"));
        System.out.println(a.devolverUltimo());
        System.out.println(a.obtenerPorBarrio("Caballito"));
        a.modificarDomicilio("47633587", "Donado 2021 Villa Urquiza");
        System.out.println(a.buscarPersona("40324153"));
        a.vaciar();
        System.out.println(a.listarPersonas());
        
    }

}