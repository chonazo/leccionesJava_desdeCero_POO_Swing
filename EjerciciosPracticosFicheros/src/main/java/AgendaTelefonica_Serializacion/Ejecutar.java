/*
- Enunciado:

A partir del codigo dado crear dos métodos más en la clase 
agenda que nos permita añadir contactos a un fichero con extension .age

Un método será para exportar los contactos que tengamos en la actual agenda y otro que sea para 
importar los contactos de un fichero que se le pase como parametro.

Todo ello se hará con serialización, piensa que puedes cambiar.*/
package AgendaTelefonica_Serializacion;

import java.io.IOException;
import java.util.Scanner;

public class Ejecutar {

    public static void main(String[] args) throws ClassNotFoundException {
         Scanner teclado = new Scanner(System.in);
         
         
         
        /*Contacto c1 = new Contacto("Fer", 111111);
        Contacto c2 = new Contacto("Nando", 222222);
        Contacto c3 = new Contacto("Pepe", 333333);
        Contacto c4 = new Contacto("Jose", 444444);
        Contacto c5 = new Contacto("DDR", 555555);
        
        Agenda agenda = new Agenda();
        
        agenda.aniadirContacto(c1);
        agenda.aniadirContacto(c2);
        agenda.aniadirContacto(c3);
        agenda.aniadirContacto(c4);
        agenda.aniadirContacto(c5);
        
        agenda.exportarContactos();
        */
        
        Agenda agenda = new Agenda();
        
        try {
            
            Contacto c1 = new Contacto("Fer", 111111);
            agenda.aniadirContacto(c1);
            
            agenda.ImportarContacto("contactos.age");
            
            agenda.listarContactos();
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

}
