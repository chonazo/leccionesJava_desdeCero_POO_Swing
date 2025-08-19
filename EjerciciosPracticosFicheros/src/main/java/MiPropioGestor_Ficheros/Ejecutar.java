package MiPropioGestor_Ficheros;

import java.util.ArrayList;

public class Ejecutar {

    public static void main(String[] args) {

        GestorFicheroSerializado<Persona> gestor = new GestorFicheroSerializado("datos.ddr");
       
        Persona p1 = new Persona(20, "Fernando");
        Persona p2 = new Persona(30, "Manuel");
        Persona p3 = new Persona(40, "Pablo");
        
        gestor.guardarDato(p1);
        gestor.guardarDato(p2);
        gestor.guardarDato(p3);
        
        System.out.println("Guardado con exito");
        
        
        
        gestor.mostrarDatos();/*
        
        Persona p1 = new Persona("Fernando");
        System.out.println(gestor.existeDato(p1));
        
        gestor.borrarDato(p1);
        
        System.out.println("");
        
        gestor.mostrarDatos();
        
        */
        ArrayList<Persona> personas = gestor.getDatos();
        for (Persona p : personas) {
            System.out.println(p);
        }
        
        
        
        
    }

}
/*- Enunciado:

Vamos a crear un gestor de fichero serializado. Contendra lo siguiente:
 
 - Atributos: fichero y arraylist de objetos.

 - obtenerDatos(): trae toda la informacion de un fichero.
 - guardarDato(objeto): guarda un objeto en el fichero y en la lista
 - mostrarDatos(): muestra el contenido de la lista.
 - existeDato(T elemento): indica si existe ese elemento.
 - borrarDato(T elemento): borra un objeto de la lista y del fichero.*/