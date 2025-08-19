package InvertirPalabra;

import java.util.Scanner;

public class EjecutarPalabraInvertida {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Palabra palabraInvertida = new Palabra();
        String palabra;
        int longitud;

        System.out.print("Escriba la palabra a invertir: ");
        palabra = teclado.next();

        longitud = palabra.length();
        String palabra_ivertida = palabraInvertida.invertirPalabra(palabra, longitud - 1);
        System.out.println("La pabla invertida es: " + palabra_ivertida);
    }

}
