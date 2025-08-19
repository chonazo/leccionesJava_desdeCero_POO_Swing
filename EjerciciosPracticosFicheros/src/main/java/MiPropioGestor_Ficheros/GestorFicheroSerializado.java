package MiPropioGestor_Ficheros;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class GestorFicheroSerializado<T> {

    private File fichero;
    private ArrayList<T> datos;

    public GestorFicheroSerializado(String fichero) {
        this.fichero = new File(fichero);
        this.datos = new ArrayList();
        obtenerDatos();
    }

    public GestorFicheroSerializado(File fichero) {
        this.fichero = fichero;
        this.datos = new ArrayList();
        obtenerDatos();
    }

    //Este metodo Obtiene todos los datos de un fichero serializado y los mete en una lista
    public void obtenerDatos() {

        if (fichero.exists()) {
            T elemento;

            try {

                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichero));

                while (true) {
                    elemento = (T) ois.readObject();
                    datos.add(elemento);
                }

            } catch (IOException | ClassNotFoundException ex) {
                ex.printStackTrace(System.out);
            }
        }

    }

    //Este metodo guarda el elemento T en el fichero y en la lista
    public void guardarDato(T elemento) {
        if (fichero.exists() && fichero.length() > 0) {
            //Uso MiObjectOutpuStrean para evitar problemas de cabecera 
            try {

                MiObjectOutputStream oos = new MiObjectOutputStream(new FileOutputStream(fichero, true));

                oos.writeObject(elemento);
                oos.close();

            } catch (IOException ex) {
                ex.printStackTrace();
            }

        } else {

            try {
                // Se usa ObjectOutputStream para crear la cabecera

                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichero));

                oos.writeObject(elemento);
                oos.close();

            } catch (FileNotFoundException ex) {
                Logger.getLogger(GestorFicheroSerializado.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(GestorFicheroSerializado.class.getName()).log(Level.SEVERE, null, ex);
            }

        }

        datos.add(elemento);

    }

    //Metodo para obtener los datos 
    public ArrayList<T> getDatos() {
        return datos;
    }

    //Muestra los datos de la lista, la clase debe tener un toString
    public void mostrarDatos() {
        for (T e : datos) {
            System.out.println(e);
        }
    }

    public boolean existeDato(T elemento) {

        for (T e : datos) {
            if (e.equals(elemento)) {
                return true;
            }
        }

        return false;

    }

    public void borrarDato(T elemento) {

        if (datos.remove(elemento)) {
            ArrayList<T> copia = datos;
            datos = new ArrayList<>();

            fichero.delete();

            for (T e : copia) {
                guardarDato(e);
            }
        }

    }

}
