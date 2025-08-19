package ControlPromedio;

import java.util.ArrayList;

public class Ejecutar {
    
    public static void main(String[] args) {
        ArrayList<Double> alutra = new ArrayList();
        int N;
        double media;

        //Invocamos al metodo que nos diga cuantos alumnos son
        N = Altura.cantidadAlumno();
        //Con este metodo leemos la altura de los N alumnos
        Altura.leerAlturas(alutra, N);
        //Con este metodo calculamos el promedio (media) de las alturas
        media = Altura.calcularMedia(alutra);
        //Mostramos en pantalla los resultados 
        Altura.mostrarResultados(alutra, media);
        
    }
    
}
