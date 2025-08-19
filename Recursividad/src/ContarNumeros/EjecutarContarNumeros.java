package ContarNumeros;

import java.util.Scanner;

public class EjecutarContarNumeros {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int numero;
        int resultado;
        Numeros numeros = new Numeros();

        System.out.print("Ingresar un numero: ");
        numero = teclado.nextInt();

        resultado = numeros.contarDigitos(numero);

        System.out.println("La cantidad de los numeros es: " + resultado);

    }

}
