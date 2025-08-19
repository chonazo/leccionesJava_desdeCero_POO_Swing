package AgendaTelefonica;

import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.SpringLayout;

public class Registro {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion, telefono, tamañoAgenda;
        String nombre;
        Contacto contacto;

        tamañoAgenda = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite el tamaño que quiere para su agenda, pero por defecto la agenda ya tiene 10 espacios para registro: "));
        Agenda agendaTelefonica = new Agenda(tamañoAgenda);
        
        do{
            System.out.println("*** BIENVENIDO AL MENU DE LA AGENDA TELEFONICA ***");
            System.out.println("1. Añadir contacto");
            System.out.println("2. Listar contacto");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Comprobar si existe un contacto");
            System.out.println("5. Eliminar contacto");
            System.out.println("6. Comprobar contactos disponibles");
            System.out.println("7. Comprobar si la agenda esta llena");
            System.out.println("Salir");
            System.out.println("Digite una de estas opciones: ");
            opcion = teclado.nextInt();
            switch (opcion){
                case 1:
                    System.out.print("Digite su nombre: ");
                    nombre = teclado.next();
                    
                    System.out.print("Digite su telefono: ");
                    telefono = teclado.nextInt();
                    
                    contacto = new Contacto(nombre, telefono);
                    agendaTelefonica.añadirContacto(contacto);
                    System.out.println("");
                    break;
                    
                case 2:
                    agendaTelefonica.listarContactos();
                    System.out.println("");
                    break;
                    
                    
                case 3:
                    System.out.print("Escriba el nombre de contacto que quiere buscar: ");
                    nombre = teclado.next();
                    agendaTelefonica.buscarContacto(nombre);
                    System.out.println("");
                    break;
                case 4:
                    System.out.print("Escriba el nombre de contacto que quiere eliminar: ");
                    nombre = teclado.next();
                    contacto = new Contacto(nombre);
                    if(agendaTelefonica.comprobarSiExisteContacto(contacto)){
                        System.out.println("El contacto ya existe");
                    }else {
                        System.out.println("El contacto no existe");
                    }
                    System.out.println("");
                    break;
                
                case 5:
                    System.out.print("Digite el nombre: ");
                    nombre=teclado.next();
                    contacto = new Contacto(nombre);
                    agendaTelefonica.eliminarContacto(contacto);
                    System.out.println("");
                    break;
                    
                case 6:
                    System.out.println("Hay "+ agendaTelefonica.comprobarSiHayHuecosLibres()+" contactos");
                    System.out.println("");
                    break;
                    
                case 7:
                    if (agendaTelefonica.comprobarSiLaAgendaEstaLlena()){
                        System.out.println("La agenda esta llena");
                    }else{
                        System.out.println("Hay huecos libres para mas contactos");   
                        System.out.println("");
                }
                    break;
                
                case 8:
                    opcion = 8;
                    System.out.println("Gracias pòr participar"); 
                    System.out.println("");                
                    break;
                
                default: 
                    
                    System.out.println("La opcion no existe vuelva a intentarlo");
                    System.out.println("");
                    break;
            }
            
            
        
        
        }while(opcion != 8);

    }

}
