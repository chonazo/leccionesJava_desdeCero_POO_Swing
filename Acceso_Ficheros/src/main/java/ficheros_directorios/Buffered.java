package ficheros_directorios;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Buffered {

    public void leer() {

        try {
            FileReader entrada = new FileReader("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\ejemplo.txt");
            BufferedReader miBuffered = new BufferedReader(entrada);
            String linea = "";

            while (linea != null) {

                linea = miBuffered.readLine();

                if (linea != null) {
                    System.out.println(linea);
                }
            }

        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }

    }

    public static void main(String[] args) {

        Buffered buffered = new Buffered();
        buffered.leer();

    }

}
