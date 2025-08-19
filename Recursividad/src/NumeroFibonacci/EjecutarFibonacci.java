package NumeroFibonacci;

import java.util.Scanner;

public class EjecutarFibonacci {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RFibonacci fibo = new RFibonacci();
        System.out.print("Ingresar numero: ");
        int numero = sc.nextInt();

        System.out.println("El valor Fibonacci de : " + numero + " es: " + fibo.fibonacci(numero));
    }

}
