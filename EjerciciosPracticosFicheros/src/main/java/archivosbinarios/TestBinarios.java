package archivosbinarios;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TestBinarios {

    private void escribirBinario() throws IOException {
        try {
            FileOutputStream archivo = new FileOutputStream("personas.bin");
            ObjectOutputStream escritura = new ObjectOutputStream(archivo);

            escritura.writeObject(new Persona(15, "Chono"));
            escritura.writeObject(new Persona(16, "Richard"));
            escritura.writeObject(new Persona(17, "Niko"));
            System.out.println("Objeto añadido con exito");
            escritura.close();

        } catch (FileNotFoundException error) {
            error.printStackTrace(System.out);
        }
    }

    private void leerBinario() throws IOException {
        Persona persona;
        try {
            FileInputStream archivo = new FileInputStream("personas.bin");
            ObjectInputStream lectura = new ObjectInputStream(archivo);

            while (true) {
                persona = (Persona) lectura.readObject();
                persona.mostrarDatos();
            }

        } catch (EOFException exception) {
            return;
        } catch (FileNotFoundException error) {
            error.printStackTrace(System.out);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(TestBinarios.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    private void añadirBinario() throws IOException {
        try {
            FileOutputStream archivo = new FileOutputStream("personas.bin", true);
            AñadirContenido escritura = new AñadirContenido(archivo);

            escritura.writeObject(new Persona(15, "Chono"));
            escritura.writeObject(new Persona(16, "Richard"));
            escritura.writeObject(new Persona(17, "Niko"));
            System.out.println("Objeto añadido con exito");
            escritura.close();

        } catch (FileNotFoundException error) {
            error.printStackTrace(System.out);
        }

    }

    public static void main(String[] args) throws IOException {
        TestBinarios testBinarios = new TestBinarios();
        testBinarios.escribirBinario();
        testBinarios.añadirBinario();
        testBinarios.leerBinario();
    }

}
