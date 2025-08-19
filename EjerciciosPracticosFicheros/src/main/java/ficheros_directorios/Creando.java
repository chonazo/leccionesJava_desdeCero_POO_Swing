package ficheros_directorios;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Creando {

    public void CrearCarpeta() {
        //especificamor la ruta y el nombre de carpeta que queremos crear 

        /*tambien podemos hacer de esta manera ("C:" + File.separator + "Users" + File.separator + "Desktop" 
        + File.separator + "Prueba" + File.separator + nuevo_directorio" );*/
        File ruta = new File("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\nuevo_directorio");
        ruta.mkdir();//crear carpeta 

        //revisamos si esta creado la subcarpeta nuevo_directorio en la carpeta Prueba 
        File ruta1 = new File("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba");
        System.out.println(ruta1.getAbsolutePath());

        String[] listarArchivos = ruta1.list();

        for (int i = 0; i < listarArchivos.length; i++) {

            System.out.println(listarArchivos[i]);
        }

    }

    public void CrearDocumentos() {

        File ruta = new File("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\nuevo_doc.txt");
        // ruta.delete(); para borrar documentos o carpetas
        // ruta.createNewFile(); crea el archivo
        try {

            if (ruta.createNewFile()) {
                System.out.println("El archivo fue creado con exito");
            } else {
                System.out.println("El archivo ya existe u ocurrio un error imprevisto..");
            }

        } catch (IOException exception) {
            exception.printStackTrace(System.out);
        }

    }

    public void escribir(String archivo_destino) {

        String frase = "Esto es un ejemplo";

        try {
            FileWriter escritura = new FileWriter(archivo_destino);

            for (int i = 0; i < frase.length(); i++) {
                escritura.write(frase.charAt(i));
            }
            escritura.close();

        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }

    }

    public static void main(String[] args) {

        Creando creando = new Creando();
        //creando.CrearCarpeta();
        creando.CrearDocumentos();
        String archivo_destino = "C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\nuevo_doc.txt";
        creando.escribir(archivo_destino);

    }

}
