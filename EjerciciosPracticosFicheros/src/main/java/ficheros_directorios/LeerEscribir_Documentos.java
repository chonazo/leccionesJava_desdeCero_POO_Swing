package ficheros_directorios;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class LeerEscribir_Documentos {

    public void leeDocumentos() {

        try {
            FileReader entrada = new FileReader("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\ejemplo.txt");
            int leer = 0;

            while (leer != -1) {
                leer = entrada.read();
                char letra = (char) leer;
                System.out.print(letra);
            }
            entrada.close();
        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }

    }

    public void escribir() {

        String frase = "\nEsto es una prueba de escritura2";
       
        try {
            FileWriter escritura = new FileWriter("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\ejemplo.txt", true);
            
            //escritura.write("\nChaaaaaaauuuuu");

            for (int i = 0; i < frase.length(); i++) {
                escritura.write(frase.charAt(i));
               

            }
            escritura.close();

        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }

    }

    public static void main(String[] args) {

        LeerEscribir_Documentos leer_documentos = new LeerEscribir_Documentos();
        leer_documentos.escribir();
        leer_documentos.leeDocumentos();

    }

}
