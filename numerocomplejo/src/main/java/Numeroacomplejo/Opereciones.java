package Numeroacomplejo;

import java.util.Scanner;

public class Opereciones {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        NumeroComplejo primerNumero, segundoNumero, suma, multiplicacion;
        double a; //a
        double b;//ai
        double c;//b
        double d;//bi
        int opcion, numeroEntero;

        do {
            System.out.println("********** MENU **********");
            System.out.println("1. sumar compljos");
            System.out.println("2. multiplicar complejos");
            System.out.println("3. comprobar igualdad");
            System.out.println("4. Multiplicar entero por complejo");
            System.out.println("5. SALIR");
            System.out.print("Digite la opcion que quiera: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Digite primer numero complejo real: ");
                    a = teclado.nextFloat();

                    System.out.print("Digite primer numero complejo imaginario: ");
                    b = teclado.nextFloat();

                    System.out.print("Digite segundo numero complejo real: ");
                    c = teclado.nextFloat();

                    System.out.print("Digite segundo numero complejo imaginario: ");
                    d = teclado.nextFloat();

                    primerNumero = new NumeroComplejo(a, b);
                    segundoNumero = new NumeroComplejo(c, d);
                    suma = primerNumero.calcularSuma(segundoNumero);
                    System.out.println("la suma es: " + suma.getParteReal() + "+" + suma.getParteImaginario() + "i");
                    System.out.println("");
                    break;

                case 2:
                    System.out.print("Digite primer numero complejo real: ");
                    a = teclado.nextFloat();

                    System.out.print("Digite primer numero complejo imaginario: ");
                    b = teclado.nextFloat();

                    System.out.print("Digite segundo numero complejo real: ");
                    c = teclado.nextFloat();

                    System.out.print("Digite segundo numero complejo imaginario: ");
                    d = teclado.nextFloat();

                    primerNumero = new NumeroComplejo(a, b);
                    segundoNumero = new NumeroComplejo(c, d);
                    multiplicacion = primerNumero.calcularProducto(segundoNumero);

                    System.out.println("la suma es: " + multiplicacion.getParteReal() + " + " + multiplicacion.getParteImaginario() + " i");
                    System.out.println("");

                    break;

                case 3:
                    System.out.print("Digite primer numero complejo real: ");
                    a = teclado.nextFloat();

                    System.out.print("Digite primer numero complejo imaginario: ");
                    b = teclado.nextFloat();

                    System.out.print("Digite segundo numero complejo real: ");
                    c = teclado.nextFloat();

                    System.out.print("Digite segundo numero complejo imaginario: ");
                    d = teclado.nextFloat();

                    primerNumero = new NumeroComplejo(a, b);
                    segundoNumero = new NumeroComplejo(c, d);
                    if (primerNumero.comprobarIgualdad(segundoNumero) == true) {
                        System.out.println("Los numeros complejos son iguales");
                    } else {
                        System.out.println("Los numeros complejos no son iguales");
                    }

                    break;

                case 4:
                    System.out.print("Digite numero complejo real: ");
                    a = teclado.nextFloat();

                    System.out.print("Digite numero complejo imaginario: ");
                    b = teclado.nextFloat();

                    System.out.print("Digite un entero: ");
                    numeroEntero = teclado.nextInt();

                    primerNumero = new NumeroComplejo(a, b);
                    multiplicacion = primerNumero.multiplicarPorEntero(numeroEntero);

                    System.out.println("la multiplicacion es : " + multiplicacion.getParteReal() + " + " + multiplicacion.getParteImaginario() + " i");

                    break;

                case 5:
                    opcion = 5;
                    System.out.println("");
                    System.out.println("gracias por participar");
                    break;

                default:
                    System.out.println("");
                    System.out.println("Opcion incorrecta vuelva a intentar");
                    break;

            }
        } while (opcion != 5);

    }

}
