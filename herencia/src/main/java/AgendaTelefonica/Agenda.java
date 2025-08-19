package AgendaTelefonica;

import java.io.Serializable;

public class Agenda{
    
    private Contacto contactos[];

    public Agenda() {
        contactos = new Contacto[10];

    }

    public Agenda(int tamaño) {
        contactos = new Contacto[tamaño];
    }

    public boolean comprobarSiExisteContacto(Contacto contacto) {
        for (int i = 0; i < contactos.length; i++) {

            if (contactos[i] != null && contactos[i].equals(contacto)) {
                return true;
            }
        }
        return false;
    }

    public boolean comprobarSiLaAgendaEstaLlena() {
        for (int i = 0; i < contactos.length; i++) {
            if (contactos[i] == null) {
                return false;
            }
        }
        return true;

    }

    public void añadirContacto(Contacto contacto) {
        if (comprobarSiExisteContacto(contacto)) {
            System.out.println("El contacto ya existe, digite otro nombre");
            System.out.println("");
        } else if (comprobarSiLaAgendaEstaLlena()) {
            System.out.println("La agenda esta llena....");
        } else {
            boolean registrado = false;
            for (int i = 0; i < contactos.length && !registrado; i++) {
                if (contactos[i] == null) {
                    contactos[i] = contacto;
                    registrado = true;
                }
            }
            if (registrado = true) {
                System.out.println("El contacto se registro correctamente....");

            } else {
                System.out.println("No se ha podido registrar el contacto");
                
            }
        }
    }

    public int comprobarSiHayHuecosLibres() {
        int contadorVacios = 0;
        for (int i = 0; i < contactos.length; i++) {
            if (contactos[i] == null) {
                contadorVacios++;
            }
        }
        return contadorVacios;
    }

    public void listarContactos() {
        if (comprobarSiHayHuecosLibres() == contactos.length) {
            System.out.println("Noexiste contacto para listar");
        } else {
            for (int i = 0; i < contactos.length; i++) {
                if (contactos[i] != null) {
                    System.out.println("Nombre: " + contactos[i].getNombre());
                    System.out.println("telefono: " + contactos[i].getTelefono());
                }
            }
        }
    }

    public void buscarContacto(String nombre) {
        boolean encontrado = false;

        for (int i = 0; i < contactos.length && !encontrado; i++) {
            if (contactos[i] != null && contactos[i].getNombre().trim().equalsIgnoreCase(nombre.trim())) {
                System.out.println("El contacto con el nombre " + contactos[i].getNombre() + " ya existe");
                System.out.println("Su telefono es tel. " + contactos[i].getTelefono());
                encontrado = true;
            } 
            else {
                System.out.println("El contacto con el nombre [ " + nombre + " ] no se ha encotrado");
            }
        }
    }

    public void eliminarContacto(Contacto contacto) {
        boolean eliminado = false;

        for (int i = 0; i < contactos.length && !eliminado; i++) {
            if (contactos[i] != null && contactos[i].equals(contacto)) {
                contactos[i] = null;
                eliminado = true;

            }

        }
        
        if(eliminado == true){
            System.out.println("El contacto se ha eliminado");
        }
        
        else{
            System.out.println("El contacto no se ha podido eliminar");
        }

    }
}
