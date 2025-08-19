package FactorialConRecursividad;

public class CalcularFactorial {

    public int Factorial(int x) {
        if (x > 0) {
            int resultado = x * Factorial(x - 1);
            return resultado;
        }
        return 1;//se retorna 1 `para que el valor sea positivo
    }
}
