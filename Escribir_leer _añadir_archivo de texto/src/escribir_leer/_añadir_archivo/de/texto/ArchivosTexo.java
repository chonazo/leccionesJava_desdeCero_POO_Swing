package escribir_leer._añadir_archivo.de.texto;

import java.io.*;

public class ArchivosTexo {

    File archivo;

    private void crearArchivoDeTexto() {
        archivo = new File("archivo1.txt");
        try {
            //(texto.delete) para borrar
            if (archivo.createNewFile()) {
                System.out.println("El archivo fue creado correctamente");
            } else {
                System.out.println("Ya existe el archivo u ocurrio un error");
            }

        } catch (IOException exception) {
            exception.printStackTrace(System.out);
        }

    }

    private void eliminarArchivoDeTexto() {

        //(texto.delete) para borrar
        if (archivo.delete()) {
            System.out.println("El archivo fue borrado correctamente");
        } else {
            System.out.println("Ocurrio un error el archivo no fue borrado correctamente");
        }

    }

    private void escribirAlArchivoDeTexto() {
        try {
            FileWriter escritura = new FileWriter("archivo.txt",true);
            escritura.write("Saludos !!!");
            escritura.write("\nProgramando en Java");
            escritura.close();
            System.out.println("Texto añadido correctamente");
        } catch (IOException exception) {
            exception.printStackTrace(System.out);
        }

    }

    private void leerArchivoDeTexto() {
        String contenido;
        try {
            
            FileReader lector = new FileReader("archivo.txt");//indicamosque vamos a leer el achivo
            BufferedReader lectura = new BufferedReader(lector); //le pasamos el objeto a leer
            contenido = lectura.readLine();
            // System.out.println(contenido);

            while (contenido != null) {
                System.out.println(contenido);
                contenido = lectura.readLine();
            }

        } catch (IOException exception) {
            exception.printStackTrace(System.out);
        }

    }

    public static void main(String[] args) {
        ArchivosTexo archivosTexo = new ArchivosTexo();
        //archivosTexo.crearArchivoDeTexto();
        archivosTexo.escribirAlArchivoDeTexto();
        archivosTexo.leerArchivoDeTexto();
    }
}
