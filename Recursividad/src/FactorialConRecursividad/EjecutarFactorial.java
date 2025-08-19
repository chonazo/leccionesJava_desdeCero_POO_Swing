package FactorialConRecursividad;

public class EjecutarFactorial {

    public static void main(String[] args) {

        CalcularFactorial calcularFactorial = new CalcularFactorial();

        int mostrar = calcularFactorial.Factorial(5);

        System.out.println("El fatorial es: " + mostrar);
    }

}
