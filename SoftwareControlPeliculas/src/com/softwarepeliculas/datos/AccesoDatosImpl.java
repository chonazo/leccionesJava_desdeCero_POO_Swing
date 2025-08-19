package com.softwarepeliculas.datos;

import com.softwarepeliculas.domain.Pelicula;
import com.softwarepeliculas.excepciones.AccesoDatosExcepcion;
import com.softwarepeliculas.excepciones.EscrituraDatosExcepcion;
import com.softwarepeliculas.excepciones.LecturaDatosExcepcion;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AccesoDatosImpl implements IAccesoDatos {

    @Override
    public boolean comprobarSiExisteArchivo(String nombreRecurso) throws AccesoDatosExcepcion {

        File archivo = new File(nombreRecurso);
        return archivo.exists();

    }

    @Override
    public List<Pelicula> listar(String nomnbreRecurso) throws LecturaDatosExcepcion {

        File archivo = new File(nomnbreRecurso);
        List<Pelicula> peliculas = new ArrayList<>();

        try {

            BufferedReader entrada = new BufferedReader(new FileReader(archivo));
            String contenido = null;
            contenido = entrada.readLine();

            while (contenido != null) {

                Pelicula pelicula = new Pelicula(contenido);
                peliculas.add(pelicula);
                contenido = entrada.readLine();
            }
            entrada.close();
        } catch (IOException exception) {

            exception.printStackTrace(System.out);
            throw new LecturaDatosExcepcion("Excepcion al listar peliculas: " + exception.getMessage());
        }
        return peliculas;

    }

    @Override
    public void escribir(Pelicula pelicula, String nombreRecurso, boolean anexar) throws EscrituraDatosExcepcion {

        File archivo = new File(nombreRecurso);

        try {
            PrintWriter salida = new PrintWriter(new FileWriter(archivo, anexar));
            salida.println(pelicula.toString());
            salida.close();
            System.out.println("");
            System.out.println("Se ha añadido la pelicula: " + pelicula);
            System.out.println("");

        } catch (IOException exception) {
            exception.printStackTrace(System.out);
            throw new EscrituraDatosExcepcion("Excepcion al escribir en el archivo: " + exception.getMessage());
        }

    }

    @Override
    public String buscar(String nombreRecurso, String buscar) throws LecturaDatosExcepcion {

        File archivo = new File(nombreRecurso);
        String resultado = null;

        try {

            BufferedReader entrada = new BufferedReader(new FileReader(archivo));
            String linea = null;
            linea = entrada.readLine();
            int indice = 1;

            while (linea != null) {
                if (buscar != null && buscar.equalsIgnoreCase(linea)) {
                    System.out.println("");
                    resultado = "Pelicula " + linea + "encontrada en el indice " + indice;
                    break;
                }
                linea = entrada.readLine();
                indice++;
            }
            entrada.close();
        } catch (IOException exception) {
            exception.printStackTrace(System.out);
            throw new LecturaDatosExcepcion("Excepcion al buscar la pelicula: " + exception.getMessage());
        }
        return resultado;

    }

    @Override
    public void crear(String nombreRecurso) throws AccesoDatosExcepcion {

        File archivo = new File(nombreRecurso);

        try {
            PrintWriter salida = new PrintWriter(new FileWriter(archivo));
            salida.close();
            System.out.println("*** Se ha creado un archivo nuevo ... ***");
        } catch (IOException exception) {

            exception.printStackTrace(System.out);
            throw new AccesoDatosExcepcion("Excepcion al crear archivo: " + exception.getMessage());

        }

    }

    @Override
    public void borrar(String nombreRecurso) throws AccesoDatosExcepcion {

        File archivo = new File(nombreRecurso);

        if (archivo.exists()) {
            archivo.delete();

        }
        System.out.println("*** !!Atencion ..... Se ha borrado el archivo... ***");
    }

}
