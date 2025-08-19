package creaciondemetodos;

import java.util.Scanner;

public class Operacion {

    Scanner teclado = new Scanner(System.in);
    int numUno, numDos, suma, resta, division, multiplicacion;

    public void Suma() {
        suma = numUno + numDos;
        System.out.println("El resultado de la suma es: " + suma);
    }

    public void Resta() {
        resta = numUno - numDos;
        System.out.println("El resultado de la resta es: " + resta);
    }

    public void Division() {
        division = numUno / numDos;
        System.out.println("El resultado de la division es: " + division);
    }

    public void Multiplicacion() {
        multiplicacion = numUno * numDos;
        System.out.println("El resultado de la multiplicacion es: " + multiplicacion);
    }

    public void Menu() {
        System.out.println("\n\t*****Bienvenidos al programa de operaciones*****");
        System.out.println("Precione 1. para sumar");
        System.out.println("Precione 2. para restar");
        System.out.println("Precione 3. para Dividir");
        System.out.println("Precione 4. para multiplicar");
        System.out.println("Precione 5. para SALIR y terminar el programa");
        System.out.println("");
    }

    public void PedirNumeros() {
        System.out.print("Ingrese el primer numero: ");
        numUno = teclado.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        numDos = teclado.nextInt();

    }

    public void EjecutarPrograma() {
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.print("Elija una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    PedirNumeros();
                    Suma();

                    break;

                case 2:
                    PedirNumeros();
                    Resta();

                    break;

                case 3:
                    PedirNumeros();
                    Division();
                    break;

                case 4:
                    PedirNumeros();
                    Multiplicacion();
                    break;

                case 5:
                    System.out.println("");
                    System.out.println("Gracias por participar...");
                    opcion = 5;
                    break;
                default:
                    System.out.println("");
                    System.out.println("La opcion ingresada no es validad, vuelva a intentar");
                    System.out.println("");
                    break;

            }
        } while (opcion != 5);
    }
}
