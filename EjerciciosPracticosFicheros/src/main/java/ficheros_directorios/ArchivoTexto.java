
package ficheros_directorios;

import java.io.File;
import java.io.IOException;

public class ArchivoTexto {

    public static void main(String[] args) {
        
        //Clase file
        //File archivo = new File("prueba.txt");
        File texto = new File("C:\\Users\\varios.SALEMMA\\Desktop\\chono doc\\prueba.txt");
        try {
            //(texto.delete) para borrar
            if (texto.createNewFile()) {
                System.out.println("El archivo fue creado correctamente");
            } else {
                System.out.println("Ya existe el archivo - ocurrio un error");
            }

        } catch (IOException exception) {
            exception.printStackTrace(System.out);
        }
        System.out.println("");

        //creamos archivos
        File carpeta = new File("Directorio");
        if (carpeta.mkdir()) {
            System.out.println("El archivo fue creado correctamente");
        } else {
            System.out.println("Ya existe el archivo - ocurrio un error");
        }
        //nombre del archivo
        System.out.println("Nombre del archivo: " + texto.getName());
        //link del archivo
        System.out.println("La ruta del archivo es: " + texto.getAbsolutePath());
        //saber si existe el archivo
        System.out.println("Existe el archivo: " + texto.exists());
        //saber si se puede escribir en el archivo
        System.out.println("Se puede escribir en el archivo: "+texto.canWrite());
        //saber si se puede leer el archivo
        System.out.println("se puede leer el archivo: "+texto.canRead());
        //saber la longitud de texto guardado en el archivo
        System.out.println("La longitud es "+ texto.length());
        
    }
    
}
