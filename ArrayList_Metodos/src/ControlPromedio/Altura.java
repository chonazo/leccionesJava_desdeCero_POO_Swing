
/*Se crea un programa que inserte n alturas de alumnos en un ArrayList.
Se usarán  diferentes métodos para realizar determinadas acciones.
Un método que nos lea las alturas por teclado, y las almacene en el ArrayList.
Otro método que nos calcule la media de esas alturas del ArrayList, y nos devuelve esa media.
Otro método que nos devuelva en pantalla las alturas.
Al final el programa nos dirá cualés alturas son superior a la media,
Y cuáles son inferio*/
package ControlPromedio;

import java.util.ArrayList;
import java.util.Scanner;

public class Altura {

    //Metodo para pedir por teclado la cantidad de alumnos de la clase
    public static int cantidadAlumno() {
        Scanner teclado = new Scanner(System.in);
        int cant = 0;

        do {
            System.out.print("Intruduce numero de alumnos: ");
            cant = teclado.nextInt();
        } while (cant > 1);
        return cant;

    }

    //este metodo va recibir en el ArrayList la cantidad de alumnos de la clase
    //Pedira por teclado las alturas de todos los alumnos y los va guardar en el ArrayList
    public static void leerAlturas(ArrayList<Double> arr, int n) {
        Scanner teclado = new Scanner(System.in);

        double alto = 0;

        for (int i = 1; i < n; i++) {
            do {
                System.out.print("Ingrese la altura del " + i + "º alumno: ");
                alto = teclado.nextDouble();
            } while (alto <= 0);
            arr.add(alto);//Al finalizar el ArrayList se añade la altura del alumno
        }

    }

    //Este metodo recibe al ArrayList con todas las alturas ya capturadas.
    //calcula y alfinal devolvera un dato double que es la media 
    public static double calcularMedia(ArrayList<Double> arr) {
        double media = 0;
        for (double temp : arr) {
            media = media + temp;

        }
        return media / arr.size();
    }

    /*En este metodo se muestra todas las alturas alamcenadas en el ArrayLsit con esas alturas
    se calcula la media y muestra cuantos alumnos hay con alturas superior a la media y cuantos
    hay con la altura inferior*/
    public static void mostrarResultados(ArrayList<Double> arr, double media) {
        int superior = 0, inferior = 0;
        System.out.println("Alturas introducidas");
        System.out.print("[ " + arr + " ]");
        for(Double temp : arr){
            if(temp > media){
                superior++;
            }else if(temp < media){
                inferior++;
            }
            
            
        }
        
        System.out.println("La media es: "+media);
        System.out.println("Hay "+superior+" alumnos mas altos que la media");
        System.out.println("Hay "+inferior+" alumnos mas bajos que la media");

    }

}
